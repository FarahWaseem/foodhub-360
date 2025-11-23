import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useForm } from 'react-hook-form'
import toast from 'react-hot-toast'
import { MapPin, CreditCard, Wallet, Banknote } from 'lucide-react'
import { useAuthStore } from '@/store/authStore'
import { useCartStore } from '@/store/cartStore'
import { ordersApi, CreateOrderRequest } from '@/api/orders'
import { PaymentMethod } from '@/types'

interface CheckoutForm {
  addressId: string
  newAddress?: {
    street: string
    city: string
    phone: string
  }
  paymentMethod: PaymentMethod
  notes?: string
}

export default function Checkout() {
  const navigate = useNavigate()
  const { customer } = useAuthStore()
  const { items, restaurantId, getSubtotal, clearCart } = useCartStore()
  const [isLoading, setIsLoading] = useState(false)
  const [useNewAddress, setUseNewAddress] = useState(false)

  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<CheckoutForm>()

  const subtotal = getSubtotal()
  const deliveryFee = 5
  const tax = subtotal * 0.16
  const total = subtotal + deliveryFee + tax

  const onSubmit = async (data: CheckoutForm) => {
    if (!customer || !restaurantId) {
      toast.error('خطأ في البيانات')
      return
    }

    try {
      setIsLoading(true)

      let deliveryAddress
      if (useNewAddress && data.newAddress) {
        deliveryAddress = data.newAddress
      } else {
        const address = customer.addresses.find((addr) => addr.id === data.addressId)
        if (!address) {
          toast.error('الرجاء اختيار عنوان التوصيل')
          return
        }
        deliveryAddress = {
          street: address.street,
          city: address.city,
          phone: address.phone || customer.phone,
        }
      }

      const orderData: CreateOrderRequest = {
        customerId: customer.customerId,
        restaurantId: restaurantId,
        branchId: 'branch-001', // Default branch
        items: items.map((item) => ({
          itemId: item.itemId,
          name: item.name,
          quantity: item.quantity,
          unitPrice: item.price,
        })),
        deliveryAddress,
        paymentMethod: data.paymentMethod,
        notes: data.notes,
      }

      const order = await ordersApi.createOrder(orderData)
      
      clearCart()
      toast.success('تم إنشاء الطلب بنجاح')
      navigate(`/orders/${order.orderId}`)
    } catch (error: any) {
      console.error('Checkout error:', error)
      toast.error(error.response?.data?.message || 'فشل إنشاء الطلب. حاول مرة أخرى.')
    } finally {
      setIsLoading(false)
    }
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-8">إتمام الطلب</h1>

      <form onSubmit={handleSubmit(onSubmit)}>
        <div className="grid lg:grid-cols-3 gap-8">
          {/* Checkout Form */}
          <div className="lg:col-span-2 space-y-6">
            {/* Delivery Address */}
            <div className="card">
              <div className="flex items-center space-x-2 space-x-reverse mb-4">
                <MapPin className="h-6 w-6 text-primary-600" />
                <h2 className="text-xl font-bold">عنوان التوصيل</h2>
              </div>

              {!useNewAddress && customer?.addresses && customer.addresses.length > 0 ? (
                <div className="space-y-3">
                  {customer.addresses.map((address) => (
                    <label
                      key={address.id}
                      className="flex items-start p-4 border-2 border-gray-200 rounded-lg cursor-pointer hover:border-primary-600 transition"
                    >
                      <input
                        type="radio"
                        {...register('addressId', { required: !useNewAddress })}
                        value={address.id}
                        className="mt-1"
                      />
                      <div className="mr-3">
                        <p className="font-medium">{address.type}</p>
                        <p className="text-gray-600 text-sm">{address.street}</p>
                        <p className="text-gray-600 text-sm">{address.city}</p>
                      </div>
                    </label>
                  ))}
                  <button
                    type="button"
                    onClick={() => setUseNewAddress(true)}
                    className="text-primary-600 hover:text-primary-700 text-sm"
                  >
                    + إضافة عنوان جديد
                  </button>
                </div>
              ) : (
                <div className="space-y-4">
                  <input
                    type="text"
                    {...register('newAddress.street', { required: useNewAddress })}
                    className="input"
                    placeholder="الشارع والرقم"
                  />
                  <input
                    type="text"
                    {...register('newAddress.city', { required: useNewAddress })}
                    className="input"
                    placeholder="المدينة"
                  />
                  <input
                    type="tel"
                    {...register('newAddress.phone', { required: useNewAddress })}
                    className="input"
                    placeholder="رقم الهاتف"
                  />
                  {!useNewAddress && customer?.addresses && customer.addresses.length > 0 && (
                    <button
                      type="button"
                      onClick={() => setUseNewAddress(false)}
                      className="text-primary-600 hover:text-primary-700 text-sm"
                    >
                      اختيار عنوان محفوظ
                    </button>
                  )}
                </div>
              )}
            </div>

            {/* Payment Method */}
            <div className="card">
              <div className="flex items-center space-x-2 space-x-reverse mb-4">
                <CreditCard className="h-6 w-6 text-primary-600" />
                <h2 className="text-xl font-bold">طريقة الدفع</h2>
              </div>

              <div className="space-y-3">
                <label className="flex items-center p-4 border-2 border-gray-200 rounded-lg cursor-pointer hover:border-primary-600 transition">
                  <input
                    type="radio"
                    {...register('paymentMethod', { required: true })}
                    value="CASH"
                    className="ml-3"
                  />
                  <Banknote className="h-5 w-5 text-gray-600 ml-2" />
                  <span className="font-medium">الدفع عند الاستلام (كاش)</span>
                </label>

                <label className="flex items-center p-4 border-2 border-gray-200 rounded-lg cursor-pointer hover:border-primary-600 transition">
                  <input
                    type="radio"
                    {...register('paymentMethod', { required: true })}
                    value="CREDIT_CARD"
                    className="ml-3"
                  />
                  <CreditCard className="h-5 w-5 text-gray-600 ml-2" />
                  <span className="font-medium">بطاقة ائتمان</span>
                </label>

                <label className="flex items-center p-4 border-2 border-gray-200 rounded-lg cursor-pointer hover:border-primary-600 transition">
                  <input
                    type="radio"
                    {...register('paymentMethod', { required: true })}
                    value="MOBILE_WALLET"
                    className="ml-3"
                  />
                  <Wallet className="h-5 w-5 text-gray-600 ml-2" />
                  <span className="font-medium">محفظة إلكترونية</span>
                </label>
              </div>
              {errors.paymentMethod && (
                <p className="text-red-500 text-sm mt-2">الرجاء اختيار طريقة الدفع</p>
              )}
            </div>

            {/* Order Notes */}
            <div className="card">
              <h2 className="text-xl font-bold mb-4">ملاحظات الطلب (اختياري)</h2>
              <textarea
                {...register('notes')}
                className="input min-h-[100px]"
                placeholder="أي ملاحظات خاصة للمطعم..."
              />
            </div>
          </div>

          {/* Order Summary */}
          <div className="lg:col-span-1">
            <div className="card sticky top-20">
              <h2 className="text-xl font-bold mb-4">ملخص الطلب</h2>

              <div className="space-y-2 mb-4">
                {items.map((item) => (
                  <div key={item.itemId} className="flex justify-between text-sm">
                    <span className="text-gray-600">
                      {item.quantity}x {item.name}
                    </span>
                    <span>{(item.price * item.quantity).toFixed(2)} ₪</span>
                  </div>
                ))}
              </div>

              <div className="space-y-3 pt-4 border-t border-gray-200">
                <div className="flex justify-between">
                  <span className="text-gray-600">المجموع الفرعي</span>
                  <span className="font-medium">{subtotal.toFixed(2)} ₪</span>
                </div>
                <div className="flex justify-between">
                  <span className="text-gray-600">رسوم التوصيل</span>
                  <span className="font-medium">{deliveryFee.toFixed(2)} ₪</span>
                </div>
                <div className="flex justify-between">
                  <span className="text-gray-600">الضريبة</span>
                  <span className="font-medium">{tax.toFixed(2)} ₪</span>
                </div>
                <div className="pt-3 border-t border-gray-200">
                  <div className="flex justify-between text-lg font-bold">
                    <span>الإجمالي</span>
                    <span className="text-primary-600">{total.toFixed(2)} ₪</span>
                  </div>
                </div>
              </div>

              <button
                type="submit"
                disabled={isLoading}
                className="w-full btn btn-primary py-3 text-lg mt-6 disabled:opacity-50"
              >
                {isLoading ? 'جاري تأكيد الطلب...' : 'تأكيد الطلب'}
              </button>
            </div>
          </div>
        </div>
      </form>
    </div>
  )
}


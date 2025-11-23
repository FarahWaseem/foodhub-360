import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { format } from 'date-fns'
import { ar } from 'date-fns/locale'
import { 
  CheckCircle, 
  Clock, 
  ChefHat, 
  Truck, 
  Package,
  MapPin,
  Phone,
  XCircle
} from 'lucide-react'
import toast from 'react-hot-toast'
import { ordersApi } from '@/api/orders'
import { Order, OrderStatus } from '@/types'

export default function OrderTracking() {
  const { id } = useParams()
  const navigate = useNavigate()
  const [order, setOrder] = useState<Order | null>(null)
  const [isLoading, setIsLoading] = useState(true)
  const [isCancelling, setIsCancelling] = useState(false)

  useEffect(() => {
    if (id) {
      loadOrder()
      // Poll for updates every 30 seconds
      const interval = setInterval(loadOrder, 30000)
      return () => clearInterval(interval)
    }
  }, [id])

  const loadOrder = async () => {
    if (!id) return
    
    try {
      const data = await ordersApi.getOrder(id)
      setOrder(data)
    } catch (error) {
      console.error('Failed to load order:', error)
      toast.error('فشل تحميل الطلب')
    } finally {
      setIsLoading(false)
    }
  }

  const handleCancelOrder = async () => {
    if (!id || !order) return
    
    if (!confirm('هل أنت متأكد من إلغاء الطلب؟')) {
      return
    }
    
    try {
      setIsCancelling(true)
      await ordersApi.cancelOrder(id, 'ألغي من قبل العميل')
      toast.success('تم إلغاء الطلب')
      loadOrder()
    } catch (error: any) {
      toast.error(error.response?.data?.message || 'فشل إلغاء الطلب')
    } finally {
      setIsCancelling(false)
    }
  }

  const getStatusStep = (status: OrderStatus): number => {
    const steps: Record<OrderStatus, number> = {
      [OrderStatus.PENDING]: 0,
      [OrderStatus.CONFIRMED]: 1,
      [OrderStatus.PREPARING]: 2,
      [OrderStatus.READY]: 3,
      [OrderStatus.OUT_FOR_DELIVERY]: 4,
      [OrderStatus.DELIVERED]: 5,
      [OrderStatus.CANCELLED]: -1,
    }
    return steps[status] || 0
  }

  if (isLoading) {
    return (
      <div className="container mx-auto px-4 py-16 text-center">
        <p className="text-gray-600">جاري التحميل...</p>
      </div>
    )
  }

  if (!order) {
    return (
      <div className="container mx-auto px-4 py-16 text-center">
        <p className="text-gray-600">الطلب غير موجود</p>
      </div>
    )
  }

  const currentStep = getStatusStep(order.status)
  const isCancelled = order.status === OrderStatus.CANCELLED
  const canCancel = [OrderStatus.PENDING, OrderStatus.CONFIRMED].includes(order.status)

  const trackingSteps = [
    { icon: Clock, label: 'تم الاستلام', status: OrderStatus.PENDING },
    { icon: CheckCircle, label: 'تم التأكيد', status: OrderStatus.CONFIRMED },
    { icon: ChefHat, label: 'قيد التحضير', status: OrderStatus.PREPARING },
    { icon: Package, label: 'جاهز للتوصيل', status: OrderStatus.READY },
    { icon: Truck, label: 'في الطريق', status: OrderStatus.OUT_FOR_DELIVERY },
    { icon: CheckCircle, label: 'تم التوصيل', status: OrderStatus.DELIVERED },
  ]

  return (
    <div className="container mx-auto px-4 py-8">
      <button
        onClick={() => navigate('/orders')}
        className="text-primary-600 hover:text-primary-700 mb-4"
      >
        ← العودة للطلبات
      </button>

      <div className="grid lg:grid-cols-3 gap-8">
        {/* Order Tracking */}
        <div className="lg:col-span-2 space-y-6">
          {/* Status */}
          <div className="card">
            <h2 className="text-2xl font-bold mb-2">الطلب #{order.orderId.slice(-8)}</h2>
            <p className="text-gray-600 mb-6">
              {format(new Date(order.createdAt), 'PPP p', { locale: ar })}
            </p>

            {isCancelled ? (
              <div className="bg-red-50 border-2 border-red-200 rounded-lg p-6 text-center">
                <XCircle className="h-16 w-16 text-red-500 mx-auto mb-4" />
                <h3 className="text-xl font-bold text-red-900 mb-2">تم إلغاء الطلب</h3>
                <p className="text-red-700">تم إلغاء هذا الطلب</p>
              </div>
            ) : (
              <div>
                {/* Progress Bar */}
                <div className="relative mb-12">
                  <div className="flex justify-between">
                    {trackingSteps.map((step, index) => {
                      const Icon = step.icon
                      const isCompleted = index <= currentStep
                      const isActive = index === currentStep

                      return (
                        <div key={index} className="flex flex-col items-center relative">
                          <div
                            className={`w-12 h-12 rounded-full flex items-center justify-center mb-2 transition-colors ${
                              isCompleted
                                ? 'bg-primary-600 text-white'
                                : 'bg-gray-200 text-gray-400'
                            } ${isActive ? 'ring-4 ring-primary-200' : ''}`}
                          >
                            <Icon className="h-6 w-6" />
                          </div>
                          <p className={`text-xs text-center max-w-[80px] ${
                            isCompleted ? 'font-medium' : 'text-gray-500'
                          }`}>
                            {step.label}
                          </p>
                          {index < trackingSteps.length - 1 && (
                            <div
                              className={`absolute top-6 right-12 w-full h-0.5 ${
                                index < currentStep ? 'bg-primary-600' : 'bg-gray-200'
                              }`}
                              style={{ width: 'calc(100% + 48px)' }}
                            />
                          )}
                        </div>
                      )
                    })}
                  </div>
                </div>

                {/* Estimated Time */}
                {order.estimatedDeliveryTime && (
                  <div className="bg-primary-50 border-2 border-primary-200 rounded-lg p-4">
                    <p className="text-sm text-gray-600">وقت التوصيل المتوقع</p>
                    <p className="text-xl font-bold text-primary-600">
                      {format(new Date(order.estimatedDeliveryTime), 'p', { locale: ar })}
                    </p>
                  </div>
                )}
              </div>
            )}
          </div>

          {/* Items */}
          <div className="card">
            <h3 className="text-xl font-bold mb-4">تفاصيل الطلب</h3>
            <div className="space-y-3">
              {order.items.map((item, index) => (
                <div key={index} className="flex justify-between">
                  <span className="text-gray-600">
                    {item.quantity}x {item.name}
                  </span>
                  <span className="font-medium">{item.totalPrice.toFixed(2)} ₪</span>
                </div>
              ))}
            </div>
          </div>
        </div>

        {/* Order Info */}
        <div className="lg:col-span-1 space-y-6">
          {/* Summary */}
          <div className="card">
            <h3 className="text-xl font-bold mb-4">الملخص</h3>
            <div className="space-y-3">
              <div className="flex justify-between">
                <span className="text-gray-600">المجموع الفرعي</span>
                <span>{order.subtotal.toFixed(2)} ₪</span>
              </div>
              <div className="flex justify-between">
                <span className="text-gray-600">التوصيل</span>
                <span>{order.deliveryFee.toFixed(2)} ₪</span>
              </div>
              <div className="flex justify-between">
                <span className="text-gray-600">الضريبة</span>
                <span>{order.tax.toFixed(2)} ₪</span>
              </div>
              {order.discount > 0 && (
                <div className="flex justify-between text-green-600">
                  <span>الخصم</span>
                  <span>-{order.discount.toFixed(2)} ₪</span>
                </div>
              )}
              <div className="pt-3 border-t border-gray-200 flex justify-between text-lg font-bold">
                <span>الإجمالي</span>
                <span className="text-primary-600">{order.totalAmount.toFixed(2)} ₪</span>
              </div>
            </div>
          </div>

          {/* Delivery Address */}
          <div className="card">
            <div className="flex items-center space-x-2 space-x-reverse mb-3">
              <MapPin className="h-5 w-5 text-primary-600" />
              <h3 className="font-bold">عنوان التوصيل</h3>
            </div>
            <p className="text-gray-600">{order.deliveryAddress.street}</p>
            <p className="text-gray-600">{order.deliveryAddress.city}</p>
            {order.deliveryAddress.phone && (
              <div className="flex items-center space-x-2 space-x-reverse mt-2">
                <Phone className="h-4 w-4 text-gray-400" />
                <span className="text-sm text-gray-600">{order.deliveryAddress.phone}</span>
              </div>
            )}
          </div>

          {/* Actions */}
          {canCancel && (
            <button
              onClick={handleCancelOrder}
              disabled={isCancelling}
              className="w-full btn bg-red-600 text-white hover:bg-red-700 disabled:opacity-50"
            >
              {isCancelling ? 'جاري الإلغاء...' : 'إلغاء الطلب'}
            </button>
          )}
        </div>
      </div>
    </div>
  )
}


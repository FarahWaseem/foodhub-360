import { Link, useNavigate } from 'react-router-dom'
import { ShoppingCart, Trash2, Plus, Minus } from 'lucide-react'
import { useCartStore } from '@/store/cartStore'

export default function Cart() {
  const navigate = useNavigate()
  const { items, restaurantName, updateQuantity, removeItem, getSubtotal, getTotalItems } =
    useCartStore()

  const subtotal = getSubtotal()
  const deliveryFee = 5
  const tax = subtotal * 0.16 // 16% VAT
  const total = subtotal + deliveryFee + tax

  if (items.length === 0) {
    return (
      <div className="container mx-auto px-4 py-16">
        <div className="text-center">
          <ShoppingCart className="h-24 w-24 text-gray-300 mx-auto mb-4" />
          <h2 className="text-2xl font-bold mb-2">السلة فارغة</h2>
          <p className="text-gray-600 mb-6">لم تقم بإضافة أي منتجات بعد</p>
          <Link to="/restaurants" className="btn btn-primary">
            تصفح المطاعم
          </Link>
        </div>
      </div>
    )
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-8">سلة التسوق</h1>

      <div className="grid lg:grid-cols-3 gap-8">
        {/* Cart Items */}
        <div className="lg:col-span-2 space-y-4">
          {/* Restaurant Info */}
          <div className="card bg-primary-50 border-2 border-primary-200">
            <p className="font-medium">
              الطلب من: <span className="text-primary-600">{restaurantName}</span>
            </p>
          </div>

          {/* Items */}
          {items.map((item) => (
            <div key={item.itemId} className="card">
              <div className="flex gap-4">
                <img
                  src={item.image}
                  alt={item.name}
                  className="w-24 h-24 object-cover rounded-lg"
                />
                
                <div className="flex-1">
                  <div className="flex items-start justify-between mb-2">
                    <h3 className="font-bold text-lg">{item.name}</h3>
                    <button
                      onClick={() => removeItem(item.itemId)}
                      className="text-red-500 hover:text-red-700"
                    >
                      <Trash2 className="h-5 w-5" />
                    </button>
                  </div>
                  
                  <p className="text-gray-600 text-sm mb-3">{item.description}</p>
                  
                  <div className="flex items-center justify-between">
                    <div className="flex items-center space-x-3 space-x-reverse">
                      <button
                        onClick={() => updateQuantity(item.itemId, item.quantity - 1)}
                        className="w-8 h-8 flex items-center justify-center bg-gray-200 rounded-full hover:bg-gray-300"
                      >
                        <Minus className="h-4 w-4" />
                      </button>
                      <span className="font-medium w-8 text-center">{item.quantity}</span>
                      <button
                        onClick={() => updateQuantity(item.itemId, item.quantity + 1)}
                        className="w-8 h-8 flex items-center justify-center bg-gray-200 rounded-full hover:bg-gray-300"
                      >
                        <Plus className="h-4 w-4" />
                      </button>
                    </div>
                    
                    <p className="font-bold text-lg text-primary-600">
                      {(item.price * item.quantity).toFixed(2)} ₪
                    </p>
                  </div>
                  
                  {item.specialInstructions && (
                    <p className="text-sm text-gray-600 mt-2 bg-gray-50 p-2 rounded">
                      ملاحظات: {item.specialInstructions}
                    </p>
                  )}
                </div>
              </div>
            </div>
          ))}
        </div>

        {/* Order Summary */}
        <div className="lg:col-span-1">
          <div className="card sticky top-20">
            <h2 className="text-xl font-bold mb-4">ملخص الطلب</h2>
            
            <div className="space-y-3 mb-4">
              <div className="flex justify-between">
                <span className="text-gray-600">المجموع الفرعي</span>
                <span className="font-medium">{subtotal.toFixed(2)} ₪</span>
              </div>
              <div className="flex justify-between">
                <span className="text-gray-600">رسوم التوصيل</span>
                <span className="font-medium">{deliveryFee.toFixed(2)} ₪</span>
              </div>
              <div className="flex justify-between">
                <span className="text-gray-600">الضريبة (16%)</span>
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
              onClick={() => navigate('/checkout')}
              className="w-full btn btn-primary py-3 text-lg"
            >
              إتمام الطلب ({getTotalItems()} عناصر)
            </button>
            
            <Link
              to="/restaurants"
              className="block text-center text-primary-600 hover:text-primary-700 mt-3"
            >
              إضافة المزيد من العناصر
            </Link>
          </div>
        </div>
      </div>
    </div>
  )
}


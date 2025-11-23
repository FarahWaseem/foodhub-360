import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { Package, Clock, CheckCircle, XCircle } from 'lucide-react'
import { format } from 'date-fns'
import { ar } from 'date-fns/locale'
import { useAuthStore } from '@/store/authStore'
import { ordersApi } from '@/api/orders'
import { Order, OrderStatus } from '@/types'

export default function Orders() {
  const { customer } = useAuthStore()
  const [orders, setOrders] = useState<Order[]>([])
  const [isLoading, setIsLoading] = useState(true)
  const [filter, setFilter] = useState<'all' | OrderStatus>('all')

  useEffect(() => {
    if (customer) {
      loadOrders()
    }
  }, [customer])

  const loadOrders = async () => {
    if (!customer) return
    
    try {
      setIsLoading(true)
      const data = await ordersApi.getCustomerOrders(customer.customerId)
      setOrders(data)
    } catch (error) {
      console.error('Failed to load orders:', error)
    } finally {
      setIsLoading(false)
    }
  }

  const getStatusIcon = (status: OrderStatus) => {
    switch (status) {
      case OrderStatus.DELIVERED:
        return <CheckCircle className="h-5 w-5 text-green-500" />
      case OrderStatus.CANCELLED:
        return <XCircle className="h-5 w-5 text-red-500" />
      default:
        return <Clock className="h-5 w-5 text-yellow-500" />
    }
  }

  const getStatusText = (status: OrderStatus) => {
    const statusMap: Record<OrderStatus, string> = {
      [OrderStatus.PENDING]: 'قيد الانتظار',
      [OrderStatus.CONFIRMED]: 'تم التأكيد',
      [OrderStatus.PREPARING]: 'قيد التحضير',
      [OrderStatus.READY]: 'جاهز للتوصيل',
      [OrderStatus.OUT_FOR_DELIVERY]: 'في الطريق',
      [OrderStatus.DELIVERED]: 'تم التوصيل',
      [OrderStatus.CANCELLED]: 'ملغي',
    }
    return statusMap[status] || status
  }

  const getStatusColor = (status: OrderStatus) => {
    switch (status) {
      case OrderStatus.DELIVERED:
        return 'bg-green-100 text-green-800'
      case OrderStatus.CANCELLED:
        return 'bg-red-100 text-red-800'
      case OrderStatus.OUT_FOR_DELIVERY:
        return 'bg-blue-100 text-blue-800'
      case OrderStatus.PREPARING:
        return 'bg-yellow-100 text-yellow-800'
      default:
        return 'bg-gray-100 text-gray-800'
    }
  }

  const filteredOrders = filter === 'all' 
    ? orders 
    : orders.filter((order) => order.status === filter)

  if (isLoading) {
    return (
      <div className="container mx-auto px-4 py-16 text-center">
        <p className="text-gray-600">جاري التحميل...</p>
      </div>
    )
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-8">طلباتي</h1>

      {/* Filters */}
      <div className="flex flex-wrap gap-2 mb-8">
        <button
          onClick={() => setFilter('all')}
          className={`px-4 py-2 rounded-full text-sm font-medium transition ${
            filter === 'all'
              ? 'bg-primary-600 text-white'
              : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
          }`}
        >
          الكل ({orders.length})
        </button>
        <button
          onClick={() => setFilter(OrderStatus.PENDING)}
          className={`px-4 py-2 rounded-full text-sm font-medium transition ${
            filter === OrderStatus.PENDING
              ? 'bg-primary-600 text-white'
              : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
          }`}
        >
          قيد الانتظار
        </button>
        <button
          onClick={() => setFilter(OrderStatus.OUT_FOR_DELIVERY)}
          className={`px-4 py-2 rounded-full text-sm font-medium transition ${
            filter === OrderStatus.OUT_FOR_DELIVERY
              ? 'bg-primary-600 text-white'
              : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
          }`}
        >
          في الطريق
        </button>
        <button
          onClick={() => setFilter(OrderStatus.DELIVERED)}
          className={`px-4 py-2 rounded-full text-sm font-medium transition ${
            filter === OrderStatus.DELIVERED
              ? 'bg-primary-600 text-white'
              : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
          }`}
        >
          تم التوصيل
        </button>
      </div>

      {/* Orders List */}
      {filteredOrders.length === 0 ? (
        <div className="text-center py-12">
          <Package className="h-24 w-24 text-gray-300 mx-auto mb-4" />
          <h2 className="text-2xl font-bold mb-2">لا توجد طلبات</h2>
          <p className="text-gray-600 mb-6">ابدأ بطلب طعامك المفضل</p>
          <Link to="/restaurants" className="btn btn-primary">
            تصفح المطاعم
          </Link>
        </div>
      ) : (
        <div className="space-y-4">
          {filteredOrders.map((order) => (
            <Link
              key={order.orderId}
              to={`/orders/${order.orderId}`}
              className="card hover:shadow-lg transition-shadow"
            >
              <div className="flex items-start justify-between mb-4">
                <div>
                  <h3 className="text-lg font-bold mb-1">{order.restaurantName || 'مطعم'}</h3>
                  <p className="text-sm text-gray-600">
                    {format(new Date(order.createdAt), 'PPP', { locale: ar })} - {format(new Date(order.createdAt), 'p', { locale: ar })}
                  </p>
                </div>
                <div className="flex items-center space-x-2 space-x-reverse">
                  {getStatusIcon(order.status)}
                  <span className={`px-3 py-1 rounded-full text-sm font-medium ${getStatusColor(order.status)}`}>
                    {getStatusText(order.status)}
                  </span>
                </div>
              </div>

              <div className="space-y-2 mb-4">
                {order.items.slice(0, 2).map((item, index) => (
                  <p key={index} className="text-sm text-gray-600">
                    {item.quantity}x {item.name}
                  </p>
                ))}
                {order.items.length > 2 && (
                  <p className="text-sm text-gray-600">
                    + {order.items.length - 2} عنصر آخر
                  </p>
                )}
              </div>

              <div className="flex items-center justify-between pt-4 border-t border-gray-200">
                <span className="text-sm text-gray-600">
                  {order.items.length} عنصر
                </span>
                <span className="text-lg font-bold text-primary-600">
                  {order.totalAmount.toFixed(2)} ₪
                </span>
              </div>
            </Link>
          ))}
        </div>
      )}
    </div>
  )
}


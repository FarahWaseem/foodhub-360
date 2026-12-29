import { orderApiClient } from './client'
import { Order, OrderStatus, OrderStatusUpdate } from '@/types'

// The order service calls these fields total and timeline
type OrderDto = Omit<Order, 'totalAmount' | 'trackingHistory' | 'discount'> & {
  total: number
  timeline: OrderStatusUpdate[]
}

const toOrder = ({ total, timeline, ...order }: OrderDto): Order => ({
  ...order,
  totalAmount: total,
  trackingHistory: timeline,
  discount: 0,
})

export interface CreateOrderRequest {
  customerId: string
  restaurantId: string
  branchId: string
  items: Array<{
    itemId: string
    name: string
    quantity: number
    unitPrice: number
  }>
  deliveryAddress: {
    street: string
    city: string
    phone: string
  }
  paymentMethod: string
  notes?: string
}

export const ordersApi = {
  createOrder: async (orderData: CreateOrderRequest): Promise<Order> => {
    const response = await orderApiClient.post<OrderDto>('/api/orders', orderData)
    return toOrder(response.data)
  },

  getOrder: async (orderId: string): Promise<Order> => {
    const response = await orderApiClient.get<OrderDto>(`/api/orders/${orderId}`)
    return toOrder(response.data)
  },

  getCustomerOrders: async (customerId: string): Promise<Order[]> => {
    const response = await orderApiClient.get<OrderDto[]>(`/api/orders/customer/${customerId}`)
    return response.data.map(toOrder)
  },

  cancelOrder: async (orderId: string, reason: string): Promise<Order> => {
    const response = await orderApiClient.post<OrderDto>(`/api/orders/${orderId}/cancel`, { reason })
    return toOrder(response.data)
  },

  updateOrderStatus: async (orderId: string, status: OrderStatus, note?: string): Promise<Order> => {
    const response = await orderApiClient.put<OrderDto>(
      `/api/orders/${orderId}/status`,
      null,
      {
        params: { status, note },
      }
    )
    return toOrder(response.data)
  },
}


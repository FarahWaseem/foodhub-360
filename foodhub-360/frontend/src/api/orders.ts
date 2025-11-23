import { orderApiClient } from './client'
import { Order, OrderStatus } from '@/types'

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
    const response = await orderApiClient.post<Order>('/api/orders', orderData)
    return response.data
  },

  getOrder: async (orderId: string): Promise<Order> => {
    const response = await orderApiClient.get<Order>(`/api/orders/${orderId}`)
    return response.data
  },

  getCustomerOrders: async (customerId: string): Promise<Order[]> => {
    const response = await orderApiClient.get<Order[]>(`/api/orders/customer/${customerId}`)
    return response.data
  },

  cancelOrder: async (orderId: string, reason: string): Promise<Order> => {
    const response = await orderApiClient.post<Order>(`/api/orders/${orderId}/cancel`, { reason })
    return response.data
  },

  updateOrderStatus: async (orderId: string, status: OrderStatus, note?: string): Promise<Order> => {
    const response = await orderApiClient.put<Order>(
      `/api/orders/${orderId}/status`,
      null,
      {
        params: { status, note },
      }
    )
    return response.data
  },
}


import { customerServiceClient } from './client'
import { DashboardStats, Order, Restaurant, RestaurantFormData } from '../types'

// Mock data for now - will be replaced with real API calls
export const adminApi = {
  // Dashboard Stats
  getDashboardStats: async (): Promise<DashboardStats> => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          totalOrders: 1245,
          totalRevenue: 45890.5,
          totalCustomers: 892,
          totalRestaurants: 45,
          todayOrders: 67,
          todayRevenue: 2340.75,
          pendingOrders: 12,
          activeOrders: 28,
        })
      }, 500)
    })
  },

  getRecentOrders: async (limit: number = 10): Promise<Order[]> => {
    // TODO: Replace with real API call to order service
    return new Promise((resolve) => {
      setTimeout(() => {
        const mockOrders: Order[] = Array.from({ length: limit }, (_, i) => ({
          orderId: `ORD-${Date.now()}-${i}`,
          customerId: `CUST-${i}`,
          restaurantId: `REST-${i}`,
          restaurantName: `مطعم ${i + 1}`,
          branchId: `BRANCH-${i}`,
          status: ['PENDING', 'CONFIRMED', 'PREPARING', 'OUT_FOR_DELIVERY'][
            Math.floor(Math.random() * 4)
          ] as any,
          items: [],
          subtotal: Math.random() * 100,
          deliveryFee: 5,
          tax: 2,
          discount: 0,
          totalAmount: Math.random() * 100 + 7,
          deliveryAddress: {
            type: 'HOME',
            street: 'شارع الملك فهد',
            city: 'الرياض',
          },
          paymentMethod: 'CASH' as any,
          paymentStatus: 'PENDING' as any,
          createdAt: new Date(Date.now() - Math.random() * 3600000).toISOString(),
          updatedAt: new Date().toISOString(),
          trackingHistory: [],
        }))
        resolve(mockOrders)
      }, 500)
    })
  },

  // Restaurants Management
  getAllRestaurants: async (): Promise<Restaurant[]> => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        const mockRestaurants: Restaurant[] = Array.from({ length: 20 }, (_, i) => ({
          id: `REST-${i}`,
          name: `مطعم ${['البيك', 'الطازج', 'البركة', 'الشرقي', 'الغربي'][i % 5]}`,
          description: 'وصف المطعم هنا',
          cuisine: ['عربي', 'إيطالي', 'صيني', 'هندي'][i % 4],
          rating: 4 + Math.random(),
          reviewCount: Math.floor(Math.random() * 500),
          deliveryTime: `${20 + Math.floor(Math.random() * 20)}-${30 + Math.floor(Math.random() * 20)} دقيقة`,
          deliveryFee: 5 + Math.floor(Math.random() * 10),
          minimumOrder: 20 + Math.floor(Math.random() * 30),
          image: `https://images.unsplash.com/photo-${1517248135210 + i}?w=400&h=300`,
          isOpen: Math.random() > 0.3,
          location: {
            address: `شارع الملك فهد، الرياض ${i}`,
            city: 'الرياض',
            coordinates: {
              lat: 24.7136 + Math.random() * 0.1,
              lng: 46.6753 + Math.random() * 0.1,
            },
          },
        }))
        resolve(mockRestaurants)
      }, 500)
    })
  },

  createRestaurant: async (data: RestaurantFormData): Promise<Restaurant> => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          id: `REST-${Date.now()}`,
          name: data.name,
          description: data.description,
          cuisine: data.cuisine,
          rating: data.rating || 0,
          reviewCount: 0,
          deliveryTime: '30-45 دقيقة',
          deliveryFee: data.deliveryFee,
          minimumOrder: data.minimumOrder,
          image: data.image || 'https://images.unsplash.com/photo-1517248135210',
          isOpen: data.isOpen ?? true,
          location: {
            address: data.address,
            city: data.city,
            coordinates: data.coordinates,
          },
        })
      }, 500)
    })
  },

  updateRestaurant: async (id: string, data: Partial<RestaurantFormData>): Promise<Restaurant> => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          id,
          name: data.name || '',
          description: data.description || '',
          cuisine: data.cuisine || '',
          rating: data.rating || 0,
          reviewCount: 0,
          deliveryTime: '30-45 دقيقة',
          deliveryFee: data.deliveryFee || 0,
          minimumOrder: data.minimumOrder || 0,
          image: data.image || '',
          isOpen: data.isOpen ?? true,
          location: {
            address: data.address || '',
            city: data.city || '',
            coordinates: data.coordinates || { lat: 0, lng: 0 },
          },
        })
      }, 500)
    })
  },

  deleteRestaurant: async (id: string): Promise<void> => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve()
      }, 500)
    })
  },

  // Orders Management
  getAllOrders: async (): Promise<Order[]> => {
    // TODO: Replace with real API call
    return adminApi.getRecentOrders(50)
  },

  updateOrderStatus: async (orderId: string, status: string): Promise<Order> => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          orderId,
          customerId: 'CUST-1',
          restaurantId: 'REST-1',
          restaurantName: 'مطعم 1',
          branchId: 'BRANCH-1',
          status: status as any,
          items: [],
          subtotal: 100,
          deliveryFee: 5,
          tax: 2,
          discount: 0,
          totalAmount: 107,
          deliveryAddress: {
            type: 'HOME',
            street: 'شارع الملك فهد',
            city: 'الرياض',
          },
          paymentMethod: 'CASH' as any,
          paymentStatus: 'COMPLETED' as any,
          createdAt: new Date().toISOString(),
          updatedAt: new Date().toISOString(),
          trackingHistory: [],
        })
      }, 500)
    })
  },

  // Reports & Analytics
  getRevenueReport: async (period: 'day' | 'week' | 'month' | 'year') => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({
          period,
          data: Array.from({ length: 7 }, (_, i) => ({
            date: new Date(Date.now() - i * 86400000).toISOString(),
            revenue: Math.random() * 5000,
            orders: Math.floor(Math.random() * 100),
          })),
        })
      }, 500)
    })
  },

  getTopRestaurants: async (limit: number = 10) => {
    // TODO: Replace with real API call
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve(
          Array.from({ length: limit }, (_, i) => ({
            id: `REST-${i}`,
            name: `مطعم ${i + 1}`,
            totalOrders: Math.floor(Math.random() * 500),
            totalRevenue: Math.random() * 50000,
            rating: 4 + Math.random(),
          }))
        )
      }, 500)
    })
  },
}


export interface Customer {
  customerId: string
  name: string
  email: string
  phone: string
  loyaltyPoints: number
  addresses: Address[]
  preferences: CustomerPreferences
  createdAt: string
  updatedAt: string
}

export interface Address {
  id?: string
  type: 'HOME' | 'WORK' | 'OTHER'
  street: string
  city: string
  state?: string
  zipCode?: string
  country?: string
  phone?: string
  isDefault?: boolean
}

export interface CustomerPreferences {
  language: string
  currency: string
  notifications: {
    email: boolean
    sms: boolean
    push: boolean
  }
}

export interface Restaurant {
  id: string
  name: string
  description: string
  cuisine: string
  rating: number
  reviewCount: number
  deliveryTime: string
  deliveryFee: number
  minimumOrder: number
  image: string
  isOpen: boolean
  location: {
    address: string
    city: string
    coordinates: {
      lat: number
      lng: number
    }
  }
}

export interface MenuItem {
  itemId: string
  name: string
  description: string
  price: number
  image: string
  category: string
  isAvailable: boolean
  isVegetarian?: boolean
  isSpicy?: boolean
  allergens?: string[]
}

export interface CartItem extends MenuItem {
  quantity: number
  specialInstructions?: string
}

export interface Order {
  orderId: string
  customerId: string
  restaurantId: string
  restaurantName?: string
  branchId: string
  status: OrderStatus
  items: OrderItem[]
  subtotal: number
  deliveryFee: number
  tax: number
  discount: number
  totalAmount: number
  deliveryAddress: Address
  paymentMethod: PaymentMethod
  paymentStatus: PaymentStatus
  notes?: string
  createdAt: string
  updatedAt: string
  estimatedDeliveryTime?: string
  trackingHistory: OrderStatusUpdate[]
}

export interface OrderItem {
  itemId: string
  name: string
  quantity: number
  unitPrice: number
  totalPrice: number
  specialInstructions?: string
}

export enum OrderStatus {
  PENDING = 'PENDING',
  CONFIRMED = 'CONFIRMED',
  PREPARING = 'PREPARING',
  READY = 'READY',
  OUT_FOR_DELIVERY = 'OUT_FOR_DELIVERY',
  DELIVERED = 'DELIVERED',
  CANCELLED = 'CANCELLED',
}

export enum PaymentMethod {
  CASH = 'CASH',
  CREDIT_CARD = 'CREDIT_CARD',
  DEBIT_CARD = 'DEBIT_CARD',
  MOBILE_WALLET = 'MOBILE_WALLET',
}

export enum PaymentStatus {
  PENDING = 'PENDING',
  COMPLETED = 'COMPLETED',
  FAILED = 'FAILED',
  REFUNDED = 'REFUNDED',
}

export interface OrderStatusUpdate {
  status: OrderStatus
  timestamp: string
  note?: string
}

export interface AuthRequest {
  email: string
  password: string
}

export interface AuthResponse {
  token: string
  type: string
}

export interface RegisterRequest {
  name: string
  email: string
  phone: string
  password: string
  addresses: Address[]
}

// Admin Types
export enum UserRole {
  CUSTOMER = 'CUSTOMER',
  ADMIN = 'ADMIN',
  RESTAURANT_OWNER = 'RESTAURANT_OWNER',
  DELIVERY_DRIVER = 'DELIVERY_DRIVER',
}

export interface DashboardStats {
  totalOrders: number
  totalRevenue: number
  totalCustomers: number
  totalRestaurants: number
  todayOrders: number
  todayRevenue: number
  pendingOrders: number
  activeOrders: number
}

export interface RestaurantFormData {
  name: string
  description: string
  cuisine: string
  phone: string
  email: string
  address: string
  city: string
  coordinates: {
    lat: number
    lng: number
  }
  deliveryFee: number
  minimumOrder: number
  rating?: number
  isOpen?: boolean
  image?: string
}


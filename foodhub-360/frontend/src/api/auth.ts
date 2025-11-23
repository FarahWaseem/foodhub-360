import { apiClient } from './client'
import { AuthRequest, AuthResponse, RegisterRequest, Customer } from '@/types'

export const authApi = {
  login: async (credentials: AuthRequest): Promise<AuthResponse> => {
    const response = await apiClient.post<AuthResponse>('/api/auth/login', credentials)
    return response.data
  },

  register: async (data: RegisterRequest): Promise<Customer> => {
    const response = await apiClient.post<Customer>('/api/customers', data)
    return response.data
  },

  getCurrentCustomer: async (customerId: string): Promise<Customer> => {
    const response = await apiClient.get<Customer>(`/api/customers/${customerId}`)
    return response.data
  },
}


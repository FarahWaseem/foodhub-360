import { create } from 'zustand'
import { persist } from 'zustand/middleware'
import { Customer, UserRole } from '@/types'

interface AuthState {
  token: string | null
  customer: Customer | null
  isAuthenticated: boolean
  role: UserRole
  login: (token: string, customer: Customer, role?: UserRole) => void
  logout: () => void
  updateCustomer: (customer: Customer) => void
  isAdmin: () => boolean
}

export const useAuthStore = create<AuthState>()(
  persist(
    (set, get) => ({
      token: null,
      customer: null,
      isAuthenticated: false,
      role: UserRole.CUSTOMER,
      login: (token, customer, role = UserRole.CUSTOMER) =>
        set({
          token,
          customer,
          isAuthenticated: true,
          role,
        }),
      logout: () =>
        set({
          token: null,
          customer: null,
          isAuthenticated: false,
          role: UserRole.CUSTOMER,
        }),
      updateCustomer: (customer) =>
        set({
          customer,
        }),
      isAdmin: () => {
        const state = get()
        return state.role === UserRole.ADMIN || state.role === UserRole.RESTAURANT_OWNER
      },
    }),
    {
      name: 'auth-storage',
    }
  )
)


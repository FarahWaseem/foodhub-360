import { create } from 'zustand'
import { persist } from 'zustand/middleware'
import { CartItem } from '@/types'

interface CartState {
  items: CartItem[]
  restaurantId: string | null
  restaurantName: string | null
  addItem: (item: CartItem, restaurantId: string, restaurantName: string) => void
  removeItem: (itemId: string) => void
  updateQuantity: (itemId: string, quantity: number) => void
  clearCart: () => void
  getTotalItems: () => number
  getSubtotal: () => number
}

export const useCartStore = create<CartState>()(
  persist(
    (set, get) => ({
      items: [],
      restaurantId: null,
      restaurantName: null,
      addItem: (item, restaurantId, restaurantName) =>
        set((state) => {
          // If cart has items from different restaurant, clear it
          if (state.restaurantId && state.restaurantId !== restaurantId) {
            if (!confirm('لديك عناصر من مطعم آخر. هل تريد إفراغ السلة؟')) {
              return state
            }
            return {
              items: [item],
              restaurantId,
              restaurantName,
            }
          }

          // Check if item already exists
          const existingItemIndex = state.items.findIndex(
            (i) => i.itemId === item.itemId
          )

          if (existingItemIndex >= 0) {
            const newItems = [...state.items]
            newItems[existingItemIndex].quantity += item.quantity
            return { items: newItems }
          }

          return {
            items: [...state.items, item],
            restaurantId,
            restaurantName,
          }
        }),
      removeItem: (itemId) =>
        set((state) => {
          const newItems = state.items.filter((item) => item.itemId !== itemId)
          return {
            items: newItems,
            restaurantId: newItems.length > 0 ? state.restaurantId : null,
            restaurantName: newItems.length > 0 ? state.restaurantName : null,
          }
        }),
      updateQuantity: (itemId, quantity) =>
        set((state) => {
          if (quantity <= 0) {
            return {
              items: state.items.filter((item) => item.itemId !== itemId),
            }
          }
          const newItems = state.items.map((item) =>
            item.itemId === itemId ? { ...item, quantity } : item
          )
          return { items: newItems }
        }),
      clearCart: () =>
        set({
          items: [],
          restaurantId: null,
          restaurantName: null,
        }),
      getTotalItems: () => {
        return get().items.reduce((total, item) => total + item.quantity, 0)
      },
      getSubtotal: () => {
        return get().items.reduce(
          (total, item) => total + item.price * item.quantity,
          0
        )
      },
    }),
    {
      name: 'cart-storage',
    }
  )
)


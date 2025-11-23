import { Link } from 'react-router-dom'
import { ShoppingCart, User, LogOut, LogIn, UtensilsCrossed } from 'lucide-react'
import { useAuthStore } from '@/store/authStore'
import { useCartStore } from '@/store/cartStore'

export default function Navbar() {
  const { isAuthenticated, customer, logout, isAdmin } = useAuthStore()
  const { getTotalItems } = useCartStore()
  const cartItemsCount = getTotalItems()

  return (
    <nav className="bg-white shadow-md sticky top-0 z-50">
      <div className="container mx-auto px-4">
        <div className="flex items-center justify-between h-16">
          {/* Logo */}
          <Link to="/" className="flex items-center space-x-2 space-x-reverse">
            <UtensilsCrossed className="h-8 w-8 text-primary-600" />
            <span className="text-2xl font-bold text-primary-600">FoodHub 360</span>
          </Link>

          {/* Navigation Links */}
          <div className="hidden md:flex items-center space-x-6 space-x-reverse">
            <Link to="/" className="text-gray-700 hover:text-primary-600 transition">
              الرئيسية
            </Link>
            <Link to="/restaurants" className="text-gray-700 hover:text-primary-600 transition">
              المطاعم
            </Link>
            {isAuthenticated && (
              <>
                <Link to="/orders" className="text-gray-700 hover:text-primary-600 transition">
                  طلباتي
                </Link>
                {isAdmin() && (
                  <Link to="/admin" className="text-primary-600 hover:text-primary-700 font-medium transition">
                    لوحة الإدارة
                  </Link>
                )}
              </>
            )}
          </div>

          {/* User Actions */}
          <div className="flex items-center space-x-4 space-x-reverse">
            {/* Cart */}
            <Link to="/cart" className="relative p-2 text-gray-700 hover:text-primary-600 transition">
              <ShoppingCart className="h-6 w-6" />
              {cartItemsCount > 0 && (
                <span className="absolute -top-1 -right-1 bg-primary-600 text-white text-xs font-bold rounded-full h-5 w-5 flex items-center justify-center">
                  {cartItemsCount}
                </span>
              )}
            </Link>

            {/* User Menu */}
            {isAuthenticated ? (
              <div className="flex items-center space-x-3 space-x-reverse">
                <Link
                  to="/profile"
                  className="flex items-center space-x-2 space-x-reverse text-gray-700 hover:text-primary-600 transition"
                >
                  <User className="h-6 w-6" />
                  <span className="hidden md:inline">{customer?.name}</span>
                </Link>
                <button
                  onClick={logout}
                  className="flex items-center space-x-2 space-x-reverse text-gray-700 hover:text-red-600 transition"
                >
                  <LogOut className="h-5 w-5" />
                  <span className="hidden md:inline">خروج</span>
                </button>
              </div>
            ) : (
              <Link
                to="/login"
                className="flex items-center space-x-2 space-x-reverse btn btn-primary"
              >
                <LogIn className="h-5 w-5" />
                <span>تسجيل الدخول</span>
              </Link>
            )}
          </div>
        </div>
      </div>
    </nav>
  )
}


import { useState } from 'react'
import { Star, Clock, DollarSign, Plus, Minus, ShoppingCart } from 'lucide-react'
import toast from 'react-hot-toast'
import { useCartStore } from '@/store/cartStore'
import { MenuItem } from '@/types'

// Mock data
const mockRestaurant = {
  id: 'rest-001',
  name: 'مطعم الشواء الذهبي',
  description: 'أفضل المشاوي والأطباق التقليدية',
  cuisine: 'مشاوي',
  rating: 4.5,
  reviewCount: 250,
  deliveryTime: '30-40 دقيقة',
  deliveryFee: 5,
  minimumOrder: 20,
  image: 'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=800',
  isOpen: true,
}

const mockMenuItems: MenuItem[] = [
  {
    itemId: 'item-001',
    name: 'شاورما دجاج',
    description: 'شاورما دجاج طازج مع الخضار والصلصات',
    price: 15,
    image: 'https://images.unsplash.com/photo-1529006557810-274b9b2fc783?w=300',
    category: 'ساندويتشات',
    isAvailable: true,
  },
  {
    itemId: 'item-002',
    name: 'كباب مشكل',
    description: 'مشكل من الكباب المشوي مع الأرز',
    price: 35,
    image: 'https://images.unsplash.com/photo-1603360946369-dc9bb6258143?w=300',
    category: 'مشاوي',
    isAvailable: true,
    isSpicy: true,
  },
  {
    itemId: 'item-003',
    name: 'صحن دجاج مشوي',
    description: 'نصف دجاجة مشوية مع الأرز والسلطة',
    price: 25,
    image: 'https://images.unsplash.com/photo-1598103442097-8b74394b95c6?w=300',
    category: 'مشاوي',
    isAvailable: true,
  },
  {
    itemId: 'item-004',
    name: 'فتة حمص',
    description: 'فتة حمص بالطحينة والصنوبر',
    price: 12,
    image: 'https://images.unsplash.com/photo-1599487488170-d11ec9c172f0?w=300',
    category: 'مقبلات',
    isAvailable: true,
    isVegetarian: true,
  },
]

export default function RestaurantDetails() {
  const { addItem } = useCartStore()
  const [selectedCategory, setSelectedCategory] = useState('all')
  const [quantities, setQuantities] = useState<{ [key: string]: number }>({})

  const categories = ['all', ...new Set(mockMenuItems.map((item) => item.category))]

  const filteredItems = mockMenuItems.filter(
    (item) => selectedCategory === 'all' || item.category === selectedCategory
  )

  const handleQuantityChange = (itemId: string, delta: number) => {
    setQuantities((prev) => ({
      ...prev,
      [itemId]: Math.max(0, (prev[itemId] || 0) + delta),
    }))
  }

  const handleAddToCart = (item: MenuItem) => {
    const quantity = quantities[item.itemId] || 1
    addItem(
      { ...item, quantity },
      mockRestaurant.id,
      mockRestaurant.name
    )
    toast.success(`تم إضافة ${item.name} إلى السلة`)
    setQuantities((prev) => ({ ...prev, [item.itemId]: 0 }))
  }

  return (
    <div>
      {/* Hero Section */}
      <div className="relative h-64 bg-gray-900">
        <img
          src={mockRestaurant.image}
          alt={mockRestaurant.name}
          className="w-full h-full object-cover opacity-70"
        />
        <div className="absolute inset-0 flex items-center justify-center">
          <div className="text-center text-white">
            <h1 className="text-4xl font-bold mb-2">{mockRestaurant.name}</h1>
            <p className="text-xl">{mockRestaurant.description}</p>
          </div>
        </div>
      </div>

      {/* Restaurant Info */}
      <div className="container mx-auto px-4 py-6">
        <div className="card mb-8">
          <div className="grid md:grid-cols-4 gap-6">
            <div className="flex items-center space-x-2 space-x-reverse">
              <Star className="h-6 w-6 text-yellow-400 fill-current" />
              <div>
                <p className="font-bold">{mockRestaurant.rating}</p>
                <p className="text-sm text-gray-600">({mockRestaurant.reviewCount} تقييم)</p>
              </div>
            </div>
            <div className="flex items-center space-x-2 space-x-reverse">
              <Clock className="h-6 w-6 text-primary-600" />
              <div>
                <p className="font-bold">{mockRestaurant.deliveryTime}</p>
                <p className="text-sm text-gray-600">وقت التوصيل</p>
              </div>
            </div>
            <div className="flex items-center space-x-2 space-x-reverse">
              <DollarSign className="h-6 w-6 text-primary-600" />
              <div>
                <p className="font-bold">{mockRestaurant.deliveryFee} ₪</p>
                <p className="text-sm text-gray-600">رسوم التوصيل</p>
              </div>
            </div>
            <div className="flex items-center space-x-2 space-x-reverse">
              <ShoppingCart className="h-6 w-6 text-primary-600" />
              <div>
                <p className="font-bold">{mockRestaurant.minimumOrder} ₪</p>
                <p className="text-sm text-gray-600">الحد الأدنى</p>
              </div>
            </div>
          </div>
        </div>

        {/* Category Filter */}
        <div className="flex flex-wrap gap-2 mb-8">
          {categories.map((category) => (
            <button
              key={category}
              onClick={() => setSelectedCategory(category)}
              className={`px-4 py-2 rounded-full text-sm font-medium transition ${
                selectedCategory === category
                  ? 'bg-primary-600 text-white'
                  : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
              }`}
            >
              {category === 'all' ? 'الكل' : category}
            </button>
          ))}
        </div>

        {/* Menu Items */}
        <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
          {filteredItems.map((item) => {
            const quantity = quantities[item.itemId] || 0
            
            return (
              <div key={item.itemId} className="card">
                <img
                  src={item.image}
                  alt={item.name}
                  className="w-full h-48 object-cover rounded-lg mb-4"
                />
                
                <div className="flex items-start justify-between mb-2">
                  <h3 className="text-lg font-bold">{item.name}</h3>
                  <span className="text-lg font-bold text-primary-600">{item.price} ₪</span>
                </div>
                
                <p className="text-gray-600 text-sm mb-4">{item.description}</p>
                
                <div className="flex items-center space-x-2 space-x-reverse mb-4">
                  {item.isVegetarian && (
                    <span className="px-2 py-1 bg-green-100 text-green-800 text-xs rounded">
                      نباتي
                    </span>
                  )}
                  {item.isSpicy && (
                    <span className="px-2 py-1 bg-red-100 text-red-800 text-xs rounded">
                      حار
                    </span>
                  )}
                </div>
                
                {item.isAvailable ? (
                  <div className="flex items-center justify-between">
                    <div className="flex items-center space-x-2 space-x-reverse">
                      <button
                        onClick={() => handleQuantityChange(item.itemId, -1)}
                        className="w-8 h-8 flex items-center justify-center bg-gray-200 rounded-full hover:bg-gray-300"
                        disabled={quantity === 0}
                      >
                        <Minus className="h-4 w-4" />
                      </button>
                      <span className="w-8 text-center font-medium">{quantity || 1}</span>
                      <button
                        onClick={() => handleQuantityChange(item.itemId, 1)}
                        className="w-8 h-8 flex items-center justify-center bg-gray-200 rounded-full hover:bg-gray-300"
                      >
                        <Plus className="h-4 w-4" />
                      </button>
                    </div>
                    <button
                      onClick={() => handleAddToCart(item)}
                      className="btn btn-primary flex items-center space-x-2 space-x-reverse"
                    >
                      <ShoppingCart className="h-4 w-4" />
                      <span>إضافة</span>
                    </button>
                  </div>
                ) : (
                  <div className="text-center text-gray-500">غير متوفر حالياً</div>
                )}
              </div>
            )
          })}
        </div>
      </div>
    </div>
  )
}


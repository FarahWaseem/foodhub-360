import { useState } from 'react'
import { Link } from 'react-router-dom'
import { Search, Star, Clock, DollarSign } from 'lucide-react'

// Mock data - will be replaced with API calls
const mockRestaurants = [
  {
    id: 'rest-001',
    name: 'مطعم الشواء الذهبي',
    description: 'أفضل المشاوي والأطباق التقليدية',
    cuisine: 'مشاوي',
    rating: 4.5,
    reviewCount: 250,
    deliveryTime: '30-40 دقيقة',
    deliveryFee: 5,
    minimumOrder: 20,
    image: 'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=400',
    isOpen: true,
  },
  {
    id: 'rest-002',
    name: 'بيتزا نابولي',
    description: 'بيتزا إيطالية أصلية',
    cuisine: 'إيطالي',
    rating: 4.7,
    reviewCount: 180,
    deliveryTime: '25-35 دقيقة',
    deliveryFee: 3,
    minimumOrder: 15,
    image: 'https://images.unsplash.com/photo-1513104890138-7c749659a591?w=400',
    isOpen: true,
  },
  {
    id: 'rest-003',
    name: 'برجر هاوس',
    description: 'برجر طازج ولذيذ',
    cuisine: 'أمريكي',
    rating: 4.3,
    reviewCount: 320,
    deliveryTime: '20-30 دقيقة',
    deliveryFee: 4,
    minimumOrder: 10,
    image: 'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400',
    isOpen: true,
  },
  {
    id: 'rest-004',
    name: 'سوشي توكيو',
    description: 'سوشي ياباني طازج',
    cuisine: 'ياباني',
    rating: 4.8,
    reviewCount: 95,
    deliveryTime: '35-45 دقيقة',
    deliveryFee: 7,
    minimumOrder: 25,
    image: 'https://images.unsplash.com/photo-1579584425555-c3ce17fd4351?w=400',
    isOpen: false,
  },
]

export default function Restaurants() {
  const [searchQuery, setSearchQuery] = useState('')
  const [selectedCuisine, setSelectedCuisine] = useState('all')

  const cuisines = ['all', 'مشاوي', 'إيطالي', 'أمريكي', 'ياباني', 'صيني', 'هندي']

  const filteredRestaurants = mockRestaurants.filter((restaurant) => {
    const matchesSearch = restaurant.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
      restaurant.description.toLowerCase().includes(searchQuery.toLowerCase())
    const matchesCuisine = selectedCuisine === 'all' || restaurant.cuisine === selectedCuisine
    return matchesSearch && matchesCuisine
  })

  return (
    <div className="container mx-auto px-4 py-8">
      {/* Header */}
      <div className="mb-8">
        <h1 className="text-4xl font-bold mb-4">المطاعم</h1>
        <p className="text-gray-600">اختر من بين مئات المطاعم المميزة</p>
      </div>

      {/* Search and Filters */}
      <div className="mb-8 space-y-4">
        {/* Search */}
        <div className="relative max-w-2xl">
          <Search className="absolute right-4 top-3.5 h-5 w-5 text-gray-400" />
          <input
            type="text"
            placeholder="ابحث عن مطعم..."
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
            className="input pr-12"
          />
        </div>

        {/* Cuisine Filter */}
        <div className="flex flex-wrap gap-2">
          {cuisines.map((cuisine) => (
            <button
              key={cuisine}
              onClick={() => setSelectedCuisine(cuisine)}
              className={`px-4 py-2 rounded-full text-sm font-medium transition ${
                selectedCuisine === cuisine
                  ? 'bg-primary-600 text-white'
                  : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
              }`}
            >
              {cuisine === 'all' ? 'الكل' : cuisine}
            </button>
          ))}
        </div>
      </div>

      {/* Restaurants Grid */}
      <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
        {filteredRestaurants.map((restaurant) => (
          <Link
            key={restaurant.id}
            to={`/restaurants/${restaurant.id}`}
            className="card hover:shadow-lg transition-shadow"
          >
            {/* Image */}
            <div className="relative mb-4">
              <img
                src={restaurant.image}
                alt={restaurant.name}
                className="w-full h-48 object-cover rounded-lg"
              />
              {!restaurant.isOpen && (
                <div className="absolute inset-0 bg-black bg-opacity-50 rounded-lg flex items-center justify-center">
                  <span className="text-white font-bold text-lg">مغلق حالياً</span>
                </div>
              )}
              <span className="absolute top-2 right-2 bg-white px-3 py-1 rounded-full text-sm font-medium">
                {restaurant.cuisine}
              </span>
            </div>

            {/* Info */}
            <h3 className="text-xl font-bold mb-2">{restaurant.name}</h3>
            <p className="text-gray-600 text-sm mb-4">{restaurant.description}</p>

            {/* Stats */}
            <div className="flex items-center justify-between text-sm text-gray-600">
              <div className="flex items-center space-x-1 space-x-reverse">
                <Star className="h-4 w-4 text-yellow-400 fill-current" />
                <span className="font-medium">
                  {restaurant.rating} ({restaurant.reviewCount})
                </span>
              </div>
              <div className="flex items-center space-x-1 space-x-reverse">
                <Clock className="h-4 w-4" />
                <span>{restaurant.deliveryTime}</span>
              </div>
              <div className="flex items-center space-x-1 space-x-reverse">
                <DollarSign className="h-4 w-4" />
                <span>{restaurant.deliveryFee} ₪</span>
              </div>
            </div>

            {/* Minimum Order */}
            <div className="mt-3 pt-3 border-t border-gray-200">
              <p className="text-sm text-gray-600">
                الحد الأدنى للطلب: <span className="font-medium">{restaurant.minimumOrder} ₪</span>
              </p>
            </div>
          </Link>
        ))}
      </div>

      {/* No Results */}
      {filteredRestaurants.length === 0 && (
        <div className="text-center py-12">
          <p className="text-gray-600 text-lg">لا توجد مطاعم تطابق بحثك</p>
        </div>
      )}
    </div>
  )
}


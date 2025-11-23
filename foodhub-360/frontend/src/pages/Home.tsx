import { Link } from 'react-router-dom'
import { Search, Clock, Star, Truck } from 'lucide-react'

export default function Home() {
  return (
    <div>
      {/* Hero Section */}
      <section className="bg-gradient-to-r from-primary-600 to-primary-800 text-white py-20">
        <div className="container mx-auto px-4 text-center">
          <h1 className="text-5xl font-bold mb-6">اطلب طعامك المفضل الآن</h1>
          <p className="text-xl mb-8">أفضل المطاعم في مدينتك، توصيل سريع إلى باب منزلك</p>
          
          {/* Search Bar */}
          <div className="max-w-2xl mx-auto">
            <div className="flex bg-white rounded-lg shadow-lg overflow-hidden">
              <input
                type="text"
                placeholder="ابحث عن مطعم أو طبق..."
                className="flex-1 px-6 py-4 text-gray-900 focus:outline-none"
              />
              <button className="bg-primary-600 text-white px-8 py-4 hover:bg-primary-700 transition">
                <Search className="h-6 w-6" />
              </button>
            </div>
          </div>
        </div>
      </section>

      {/* Features */}
      <section className="py-16">
        <div className="container mx-auto px-4">
          <h2 className="text-3xl font-bold text-center mb-12">لماذا FoodHub 360؟</h2>
          
          <div className="grid md:grid-cols-3 gap-8">
            <div className="text-center">
              <div className="bg-primary-100 w-20 h-20 rounded-full flex items-center justify-center mx-auto mb-4">
                <Clock className="h-10 w-10 text-primary-600" />
              </div>
              <h3 className="text-xl font-bold mb-2">توصيل سريع</h3>
              <p className="text-gray-600">توصيل طلبك في أقل من 30 دقيقة</p>
            </div>

            <div className="text-center">
              <div className="bg-primary-100 w-20 h-20 rounded-full flex items-center justify-center mx-auto mb-4">
                <Star className="h-10 w-10 text-primary-600" />
              </div>
              <h3 className="text-xl font-bold mb-2">أفضل المطاعم</h3>
              <p className="text-gray-600">مجموعة مختارة من أفضل المطاعم</p>
            </div>

            <div className="text-center">
              <div className="bg-primary-100 w-20 h-20 rounded-full flex items-center justify-center mx-auto mb-4">
                <Truck className="h-10 w-10 text-primary-600" />
              </div>
              <h3 className="text-xl font-bold mb-2">تتبع الطلب</h3>
              <p className="text-gray-600">تابع طلبك لحظة بلحظة</p>
            </div>
          </div>
        </div>
      </section>

      {/* CTA */}
      <section className="bg-gray-100 py-16">
        <div className="container mx-auto px-4 text-center">
          <h2 className="text-3xl font-bold mb-6">جاهز لطلب طعامك؟</h2>
          <p className="text-xl text-gray-600 mb-8">تصفح مئات المطاعم واطلب طعامك المفضل الآن</p>
          <Link to="/restaurants" className="btn btn-primary text-lg px-8 py-3 inline-block">
            تصفح المطاعم
          </Link>
        </div>
      </section>
    </div>
  )
}


import { useEffect, useState } from 'react'
import {
  TrendingUp,
  DollarSign,
  ShoppingBag,
  Users,
  Calendar,
  Download,
  BarChart3,
} from 'lucide-react'
import { adminApi } from '../../api/admin'
import toast from 'react-hot-toast'

const Reports = () => {
  const [period, setPeriod] = useState<'day' | 'week' | 'month' | 'year'>('week')
  const [revenueData, setRevenueData] = useState<any>(null)
  const [topRestaurants, setTopRestaurants] = useState<any[]>([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    fetchReports()
  }, [period])

  const fetchReports = async () => {
    try {
      setLoading(true)
      const [revenue, restaurants] = await Promise.all([
        adminApi.getRevenueReport(period),
        adminApi.getTopRestaurants(10),
      ])
      setRevenueData(revenue)
      setTopRestaurants(restaurants)
    } catch (error) {
      toast.error('فشل تحميل التقارير')
      console.error(error)
    } finally {
      setLoading(false)
    }
  }

  const exportReport = () => {
    toast.success('جارٍ تصدير التقرير...')
    // TODO: Implement export functionality
  }

  const periodOptions = [
    { value: 'day', label: 'اليوم' },
    { value: 'week', label: 'الأسبوع' },
    { value: 'month', label: 'الشهر' },
    { value: 'year', label: 'السنة' },
  ]

  if (loading) {
    return (
      <div className="flex items-center justify-center h-64">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-red-600"></div>
      </div>
    )
  }

  const totalRevenue = revenueData?.data?.reduce((sum: number, item: any) => sum + item.revenue, 0) || 0
  const totalOrders = revenueData?.data?.reduce((sum: number, item: any) => sum + item.orders, 0) || 0
  const avgOrderValue = totalOrders > 0 ? totalRevenue / totalOrders : 0

  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex items-center justify-between">
        <div className="flex items-center gap-4">
          <Calendar className="text-red-600" size={24} />
          <div>
            <h3 className="text-lg font-bold text-gray-800">الفترة الزمنية</h3>
            <div className="flex gap-2 mt-2">
              {periodOptions.map((option) => (
                <button
                  key={option.value}
                  onClick={() => setPeriod(option.value as any)}
                  className={`px-4 py-2 rounded-lg transition ${
                    period === option.value
                      ? 'bg-red-600 text-white'
                      : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                  }`}
                >
                  {option.label}
                </button>
              ))}
            </div>
          </div>
        </div>

        <button
          onClick={exportReport}
          className="flex items-center gap-2 bg-green-600 text-white px-4 py-2 rounded-lg hover:bg-green-700 transition"
        >
          <Download size={20} />
          <span>تصدير التقرير</span>
        </button>
      </div>

      {/* Summary Cards */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
        <div className="bg-white rounded-lg shadow p-6">
          <div className="flex items-center justify-between mb-4">
            <div className="bg-green-100 p-3 rounded-lg">
              <DollarSign className="text-green-600" size={24} />
            </div>
            <TrendingUp className="text-green-500" size={20} />
          </div>
          <h3 className="text-gray-600 text-sm mb-1">إجمالي الإيرادات</h3>
          <p className="text-3xl font-bold text-gray-800">
            ${totalRevenue.toLocaleString('en-US', { minimumFractionDigits: 2 })}
          </p>
          <p className="text-sm text-green-600 mt-2">+12.5% عن الفترة السابقة</p>
        </div>

        <div className="bg-white rounded-lg shadow p-6">
          <div className="flex items-center justify-between mb-4">
            <div className="bg-blue-100 p-3 rounded-lg">
              <ShoppingBag className="text-blue-600" size={24} />
            </div>
            <TrendingUp className="text-green-500" size={20} />
          </div>
          <h3 className="text-gray-600 text-sm mb-1">عدد الطلبات</h3>
          <p className="text-3xl font-bold text-gray-800">{totalOrders}</p>
          <p className="text-sm text-green-600 mt-2">+8.3% عن الفترة السابقة</p>
        </div>

        <div className="bg-white rounded-lg shadow p-6">
          <div className="flex items-center justify-between mb-4">
            <div className="bg-purple-100 p-3 rounded-lg">
              <BarChart3 className="text-purple-600" size={24} />
            </div>
            <TrendingUp className="text-green-500" size={20} />
          </div>
          <h3 className="text-gray-600 text-sm mb-1">متوسط قيمة الطلب</h3>
          <p className="text-3xl font-bold text-gray-800">
            ${avgOrderValue.toFixed(2)}
          </p>
          <p className="text-sm text-green-600 mt-2">+3.7% عن الفترة السابقة</p>
        </div>
      </div>

      {/* Revenue Chart */}
      <div className="bg-white rounded-lg shadow p-6">
        <div className="flex items-center justify-between mb-6">
          <h3 className="text-lg font-bold text-gray-800">الإيرادات خلال الفترة</h3>
          <div className="flex items-center gap-2 text-sm text-gray-600">
            <BarChart3 size={16} />
            <span>رسم بياني</span>
          </div>
        </div>

        {/* Simple Bar Chart */}
        <div className="space-y-3">
          {revenueData?.data?.map((item: any, index: number) => {
            const maxRevenue = Math.max(...revenueData.data.map((d: any) => d.revenue))
            const width = (item.revenue / maxRevenue) * 100

            return (
              <div key={index} className="space-y-1">
                <div className="flex items-center justify-between text-sm">
                  <span className="text-gray-600">
                    {new Date(item.date).toLocaleDateString('ar-EG', {
                      month: 'short',
                      day: 'numeric',
                    })}
                  </span>
                  <span className="font-medium text-gray-800">
                    ${item.revenue.toFixed(2)}
                  </span>
                </div>
                <div className="w-full bg-gray-200 rounded-full h-8 relative overflow-hidden">
                  <div
                    className="bg-gradient-to-r from-red-500 to-red-600 h-full rounded-full transition-all duration-500 flex items-center justify-end pr-2"
                    style={{ width: `${width}%` }}
                  >
                    <span className="text-white text-xs font-medium">
                      {item.orders} طلب
                    </span>
                  </div>
                </div>
              </div>
            )
          })}
        </div>
      </div>

      {/* Top Restaurants */}
      <div className="bg-white rounded-lg shadow">
        <div className="p-6 border-b">
          <h3 className="text-lg font-bold text-gray-800">أفضل المطاعم</h3>
        </div>
        <div className="overflow-x-auto">
          <table className="w-full">
            <thead className="bg-gray-50">
              <tr>
                <th className="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase">
                  الترتيب
                </th>
                <th className="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase">
                  المطعم
                </th>
                <th className="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase">
                  عدد الطلبات
                </th>
                <th className="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase">
                  الإيرادات
                </th>
                <th className="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase">
                  التقييم
                </th>
                <th className="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase">
                  متوسط قيمة الطلب
                </th>
              </tr>
            </thead>
            <tbody className="divide-y divide-gray-200">
              {topRestaurants.map((restaurant: any, index: number) => (
                <tr key={restaurant.id} className="hover:bg-gray-50">
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div
                      className={`w-8 h-8 rounded-full flex items-center justify-center font-bold ${
                        index === 0
                          ? 'bg-yellow-100 text-yellow-700'
                          : index === 1
                          ? 'bg-gray-100 text-gray-700'
                          : index === 2
                          ? 'bg-orange-100 text-orange-700'
                          : 'bg-blue-50 text-blue-600'
                      }`}
                    >
                      {index + 1}
                    </div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <span className="text-sm font-medium text-gray-900">
                      {restaurant.name}
                    </span>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="flex items-center gap-2">
                      <ShoppingBag size={16} className="text-gray-400" />
                      <span className="text-sm text-gray-900">
                        {restaurant.totalOrders}
                      </span>
                    </div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="flex items-center gap-2">
                      <DollarSign size={16} className="text-green-600" />
                      <span className="text-sm font-medium text-gray-900">
                        ${restaurant.totalRevenue.toLocaleString('en-US', {
                          minimumFractionDigits: 2,
                        })}
                      </span>
                    </div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <div className="flex items-center gap-1">
                      <span className="text-yellow-500">★</span>
                      <span className="text-sm text-gray-900">
                        {restaurant.rating.toFixed(1)}
                      </span>
                    </div>
                  </td>
                  <td className="px-6 py-4 whitespace-nowrap">
                    <span className="text-sm text-gray-900">
                      ${(restaurant.totalRevenue / restaurant.totalOrders).toFixed(2)}
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {/* Additional Insights */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-bold text-gray-800 mb-4">الإحصائيات الرئيسية</h3>
          <div className="space-y-4">
            <div className="flex items-center justify-between pb-3 border-b">
              <span className="text-gray-600">معدل إتمام الطلبات</span>
              <span className="text-lg font-bold text-green-600">94.5%</span>
            </div>
            <div className="flex items-center justify-between pb-3 border-b">
              <span className="text-gray-600">معدل الإلغاء</span>
              <span className="text-lg font-bold text-red-600">5.5%</span>
            </div>
            <div className="flex items-center justify-between pb-3 border-b">
              <span className="text-gray-600">متوسط وقت التوصيل</span>
              <span className="text-lg font-bold text-blue-600">32 دقيقة</span>
            </div>
            <div className="flex items-center justify-between">
              <span className="text-gray-600">رضا العملاء</span>
              <span className="text-lg font-bold text-purple-600">4.6/5</span>
            </div>
          </div>
        </div>

        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-bold text-gray-800 mb-4">أنواع المطابخ الأكثر طلباً</h3>
          <div className="space-y-3">
            {[
              { name: 'عربي', percentage: 35, color: 'bg-red-500' },
              { name: 'إيطالي', percentage: 25, color: 'bg-green-500' },
              { name: 'آسيوي', percentage: 20, color: 'bg-yellow-500' },
              { name: 'هندي', percentage: 12, color: 'bg-orange-500' },
              { name: 'أخرى', percentage: 8, color: 'bg-gray-500' },
            ].map((cuisine, index) => (
              <div key={index}>
                <div className="flex items-center justify-between mb-1">
                  <span className="text-sm text-gray-700">{cuisine.name}</span>
                  <span className="text-sm font-medium text-gray-800">
                    {cuisine.percentage}%
                  </span>
                </div>
                <div className="w-full bg-gray-200 rounded-full h-2">
                  <div
                    className={`${cuisine.color} h-2 rounded-full transition-all duration-500`}
                    style={{ width: `${cuisine.percentage}%` }}
                  />
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  )
}

export default Reports


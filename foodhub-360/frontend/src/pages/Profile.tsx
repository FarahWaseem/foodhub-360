import { useState } from 'react'
import { useForm } from 'react-hook-form'
import toast from 'react-hot-toast'
import { User, Mail, Phone, MapPin, Gift, Save } from 'lucide-react'
import { useAuthStore } from '@/store/authStore'
import { Customer } from '@/types'

interface ProfileForm {
  name: string
  phone: string
}

export default function Profile() {
  const { customer, updateCustomer } = useAuthStore()
  const [isEditing, setIsEditing] = useState(false)
  const [isLoading, setIsLoading] = useState(false)

  const {
    register,
    handleSubmit,
    formState: { errors },
    reset,
  } = useForm<ProfileForm>({
    defaultValues: {
      name: customer?.name || '',
      phone: customer?.phone || '',
    },
  })

  const onSubmit = async (data: ProfileForm) => {
    if (!customer) return

    try {
      setIsLoading(true)
      
      // In a real app, this would call an API to update the customer
      // For now, we'll just update the local state
      const updatedCustomer: Customer = {
        ...customer,
        name: data.name,
        phone: data.phone,
      }
      
      updateCustomer(updatedCustomer)
      toast.success('تم تحديث الملف الشخصي بنجاح')
      setIsEditing(false)
    } catch (error) {
      toast.error('فشل تحديث الملف الشخصي')
    } finally {
      setIsLoading(false)
    }
  }

  const handleCancel = () => {
    reset({
      name: customer?.name || '',
      phone: customer?.phone || '',
    })
    setIsEditing(false)
  }

  if (!customer) {
    return null
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-8">الملف الشخصي</h1>

      <div className="grid lg:grid-cols-3 gap-8">
        {/* Profile Info */}
        <div className="lg:col-span-2 space-y-6">
          {/* Personal Information */}
          <div className="card">
            <div className="flex items-center justify-between mb-6">
              <h2 className="text-xl font-bold">المعلومات الشخصية</h2>
              {!isEditing && (
                <button
                  onClick={() => setIsEditing(true)}
                  className="btn btn-outline"
                >
                  تعديل
                </button>
              )}
            </div>

            {isEditing ? (
              <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-2">
                    الاسم الكامل
                  </label>
                  <div className="relative">
                    <User className="absolute right-3 top-3 h-5 w-5 text-gray-400" />
                    <input
                      type="text"
                      {...register('name', {
                        required: 'الاسم مطلوب',
                        minLength: {
                          value: 3,
                          message: 'الاسم يجب أن يكون 3 أحرف على الأقل',
                        },
                      })}
                      className="input pr-10"
                    />
                  </div>
                  {errors.name && (
                    <p className="text-red-500 text-sm mt-1">{errors.name.message}</p>
                  )}
                </div>

                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-2">
                    رقم الهاتف
                  </label>
                  <div className="relative">
                    <Phone className="absolute right-3 top-3 h-5 w-5 text-gray-400" />
                    <input
                      type="tel"
                      {...register('phone', {
                        required: 'رقم الهاتف مطلوب',
                        pattern: {
                          value: /^\+?[0-9]{10,15}$/,
                          message: 'رقم الهاتف غير صحيح',
                        },
                      })}
                      className="input pr-10"
                    />
                  </div>
                  {errors.phone && (
                    <p className="text-red-500 text-sm mt-1">{errors.phone.message}</p>
                  )}
                </div>

                <div className="flex space-x-3 space-x-reverse">
                  <button
                    type="submit"
                    disabled={isLoading}
                    className="btn btn-primary disabled:opacity-50"
                  >
                    <Save className="h-4 w-4 ml-2" />
                    {isLoading ? 'جاري الحفظ...' : 'حفظ التغييرات'}
                  </button>
                  <button
                    type="button"
                    onClick={handleCancel}
                    className="btn btn-secondary"
                  >
                    إلغاء
                  </button>
                </div>
              </form>
            ) : (
              <div className="space-y-4">
                <div className="flex items-center space-x-3 space-x-reverse">
                  <User className="h-5 w-5 text-gray-400" />
                  <div>
                    <p className="text-sm text-gray-600">الاسم</p>
                    <p className="font-medium">{customer.name}</p>
                  </div>
                </div>

                <div className="flex items-center space-x-3 space-x-reverse">
                  <Mail className="h-5 w-5 text-gray-400" />
                  <div>
                    <p className="text-sm text-gray-600">البريد الإلكتروني</p>
                    <p className="font-medium">{customer.email}</p>
                  </div>
                </div>

                <div className="flex items-center space-x-3 space-x-reverse">
                  <Phone className="h-5 w-5 text-gray-400" />
                  <div>
                    <p className="text-sm text-gray-600">رقم الهاتف</p>
                    <p className="font-medium">{customer.phone}</p>
                  </div>
                </div>
              </div>
            )}
          </div>

          {/* Addresses */}
          <div className="card">
            <div className="flex items-center justify-between mb-6">
              <h2 className="text-xl font-bold">العناوين</h2>
              <button className="btn btn-outline text-sm">
                + إضافة عنوان
              </button>
            </div>

            <div className="space-y-3">
              {customer.addresses && customer.addresses.length > 0 ? (
                customer.addresses.map((address, index) => (
                  <div
                    key={index}
                    className="flex items-start space-x-3 space-x-reverse p-4 border border-gray-200 rounded-lg"
                  >
                    <MapPin className="h-5 w-5 text-gray-400 mt-0.5" />
                    <div className="flex-1">
                      <div className="flex items-center justify-between mb-1">
                        <p className="font-medium">{address.type}</p>
                        {address.isDefault && (
                          <span className="text-xs bg-primary-100 text-primary-800 px-2 py-1 rounded">
                            افتراضي
                          </span>
                        )}
                      </div>
                      <p className="text-sm text-gray-600">{address.street}</p>
                      <p className="text-sm text-gray-600">{address.city}</p>
                    </div>
                  </div>
                ))
              ) : (
                <p className="text-gray-600 text-center py-4">لا توجد عناوين محفوظة</p>
              )}
            </div>
          </div>
        </div>

        {/* Loyalty Points */}
        <div className="lg:col-span-1">
          <div className="card bg-gradient-to-br from-primary-500 to-primary-700 text-white sticky top-20">
            <div className="flex items-center space-x-2 space-x-reverse mb-4">
              <Gift className="h-6 w-6" />
              <h2 className="text-xl font-bold">نقاط الولاء</h2>
            </div>
            
            <div className="text-center py-6">
              <p className="text-6xl font-bold mb-2">{customer.loyaltyPoints || 0}</p>
              <p className="text-primary-100">نقطة</p>
            </div>
            
            <div className="bg-white bg-opacity-20 rounded-lg p-4 mt-4">
              <p className="text-sm">
                اجمع النقاط مع كل طلب واحصل على خصومات وعروض خاصة!
              </p>
            </div>
            
            <button className="w-full btn bg-white text-primary-600 hover:bg-primary-50 mt-4">
              عرض المكافآت
            </button>
          </div>
        </div>
      </div>
    </div>
  )
}


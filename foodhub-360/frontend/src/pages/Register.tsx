import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useForm } from 'react-hook-form'
import toast from 'react-hot-toast'
import { UserPlus, Mail, Lock, User, Phone, MapPin } from 'lucide-react'
import { authApi } from '@/api/auth'
import { useAuthStore } from '@/store/authStore'
import { RegisterRequest } from '@/types'

interface RegisterFormData extends RegisterRequest {
  confirmPassword: string
  street: string
  city: string
  terms: boolean
}

export default function Register() {
  const navigate = useNavigate()
  const { login } = useAuthStore()
  const [isLoading, setIsLoading] = useState(false)

  const {
    register,
    handleSubmit,
    watch,
    formState: { errors },
  } = useForm<RegisterFormData>()

  const password = watch('password')

  const onSubmit = async (data: RegisterFormData) => {
    try {
      setIsLoading(true)
      
      const registerData: RegisterRequest = {
        name: data.name,
        email: data.email,
        phone: data.phone,
        password: data.password,
        addresses: [
          {
            type: 'HOME',
            street: data.street,
            city: data.city,
            isDefault: true,
          },
        ],
      }
      
      // Register customer
      const customer = await authApi.register(registerData)
      
      // Auto login after registration
      const authResponse = await authApi.login({
        email: data.email,
        password: data.password,
      })
      
      login(authResponse.token, customer)
      
      toast.success('تم إنشاء الحساب بنجاح')
      navigate('/')
    } catch (error: any) {
      console.error('Registration error:', error)
      toast.error(error.response?.data?.message || 'فشل إنشاء الحساب. حاول مرة أخرى.')
    } finally {
      setIsLoading(false)
    }
  }

  return (
    <div className="min-h-[calc(100vh-theme(spacing.16))] flex items-center justify-center bg-gray-50 py-12 px-4">
      <div className="max-w-2xl w-full">
        <div className="card">
          {/* Header */}
          <div className="text-center mb-8">
            <div className="bg-primary-100 w-16 h-16 rounded-full flex items-center justify-center mx-auto mb-4">
              <UserPlus className="h-8 w-8 text-primary-600" />
            </div>
            <h2 className="text-3xl font-bold text-gray-900">إنشاء حساب جديد</h2>
            <p className="text-gray-600 mt-2">انضم إلى FoodHub 360 واستمتع بأفضل تجربة طلب طعام</p>
          </div>

          {/* Form */}
          <form onSubmit={handleSubmit(onSubmit)} className="space-y-6">
            <div className="grid md:grid-cols-2 gap-6">
              {/* Name */}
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
                    placeholder="أحمد محمد"
                  />
                </div>
                {errors.name && (
                  <p className="text-red-500 text-sm mt-1">{errors.name.message}</p>
                )}
              </div>

              {/* Email */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  البريد الإلكتروني
                </label>
                <div className="relative">
                  <Mail className="absolute right-3 top-3 h-5 w-5 text-gray-400" />
                  <input
                    type="email"
                    {...register('email', {
                      required: 'البريد الإلكتروني مطلوب',
                      pattern: {
                        value: /^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,}$/i,
                        message: 'البريد الإلكتروني غير صحيح',
                      },
                    })}
                    className="input pr-10"
                    placeholder="example@email.com"
                  />
                </div>
                {errors.email && (
                  <p className="text-red-500 text-sm mt-1">{errors.email.message}</p>
                )}
              </div>

              {/* Phone */}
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
                      validate: (value) => {
                        const cleaned = value.replace(/[\s\-\(\)]/g, '');
                        return (cleaned.length >= 10 && /^\+?[0-9]{10,}$/.test(cleaned)) || 
                          'رقم الهاتف غير صحيح (10 أرقام على الأقل)';
                      },
                    })}
                    className="input pr-10"
                    placeholder="+970599123456"
                  />
                </div>
                {errors.phone && (
                  <p className="text-red-500 text-sm mt-1">{errors.phone.message}</p>
                )}
              </div>

              {/* City */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  المدينة
                </label>
                <div className="relative">
                  <MapPin className="absolute right-3 top-3 h-5 w-5 text-gray-400" />
                  <input
                    type="text"
                    {...register('city', {
                      required: 'المدينة مطلوبة',
                    })}
                    className="input pr-10"
                    placeholder="غزة"
                  />
                </div>
                {errors.city && (
                  <p className="text-red-500 text-sm mt-1">{errors.city.message}</p>
                )}
              </div>
            </div>

            {/* Street Address */}
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">
                العنوان
              </label>
              <input
                type="text"
                {...register('street', {
                  required: 'العنوان مطلوب',
                })}
                className="input"
                placeholder="الشارع والرقم..."
              />
              {errors.street && (
                <p className="text-red-500 text-sm mt-1">{errors.street.message}</p>
              )}
            </div>

            <div className="grid md:grid-cols-2 gap-6">
              {/* Password */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  كلمة المرور
                </label>
                <div className="relative">
                  <Lock className="absolute right-3 top-3 h-5 w-5 text-gray-400" />
                  <input
                    type="password"
                    {...register('password', {
                      required: 'كلمة المرور مطلوبة',
                      minLength: {
                        value: 8,
                        message: 'كلمة المرور يجب أن تكون 8 أحرف على الأقل',
                      },
                      validate: {
                        hasUpperCase: (value) => 
                          /[A-Z]/.test(value) || 'يجب أن تحتوي على حرف كبير واحد على الأقل',
                        hasLowerCase: (value) => 
                          /[a-z]/.test(value) || 'يجب أن تحتوي على حرف صغير واحد على الأقل',
                        hasNumber: (value) => 
                          /[0-9]/.test(value) || 'يجب أن تحتوي على رقم واحد على الأقل',
                        hasSpecialChar: (value) => 
                          /[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/.test(value) || 
                          'يجب أن تحتوي على رمز خاص واحد على الأقل (!@#$%^&*)',
                      },
                    })}
                    className="input pr-10"
                    placeholder="••••••••"
                  />
                </div>
                {errors.password && (
                  <p className="text-red-500 text-sm mt-1">{errors.password.message}</p>
                )}
                <p className="text-xs text-gray-500 mt-1">
                  يجب أن تحتوي على 8 أحرف، حرف كبير، حرف صغير، رقم ورمز خاص
                </p>
              </div>

              {/* Confirm Password */}
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  تأكيد كلمة المرور
                </label>
                <div className="relative">
                  <Lock className="absolute right-3 top-3 h-5 w-5 text-gray-400" />
                  <input
                    type="password"
                    {...register('confirmPassword', {
                      required: 'تأكيد كلمة المرور مطلوب',
                      validate: (value) =>
                        value === password || 'كلمات المرور غير متطابقة',
                    })}
                    className="input pr-10"
                    placeholder="••••••••"
                  />
                </div>
                {errors.confirmPassword && (
                  <p className="text-red-500 text-sm mt-1">{errors.confirmPassword.message}</p>
                )}
              </div>
            </div>

            {/* Terms */}
            <div className="flex items-start">
              <input
                type="checkbox"
                {...register('terms' as any, {
                  required: 'يجب الموافقة على الشروط والأحكام',
                })}
                className="rounded border-gray-300 text-primary-600 focus:ring-primary-500 mt-1"
              />
              <label className="mr-2 text-sm text-gray-600">
                أوافق على{' '}
                <Link to="/terms" className="text-primary-600 hover:text-primary-700">
                  الشروط والأحكام
                </Link>{' '}
                و{' '}
                <Link to="/privacy" className="text-primary-600 hover:text-primary-700">
                  سياسة الخصوصية
                </Link>
              </label>
            </div>
            {errors.terms && (
              <p className="text-red-500 text-sm">{(errors.terms as any).message}</p>
            )}

            {/* Submit Button */}
            <button
              type="submit"
              disabled={isLoading}
              className="w-full btn btn-primary py-3 text-lg disabled:opacity-50 disabled:cursor-not-allowed"
            >
              {isLoading ? 'جاري إنشاء الحساب...' : 'إنشاء حساب'}
            </button>
          </form>

          {/* Login Link */}
          <div className="mt-6 text-center">
            <p className="text-gray-600">
              لديك حساب بالفعل؟{' '}
              <Link to="/login" className="text-primary-600 hover:text-primary-700 font-medium">
                سجل الدخول
              </Link>
            </p>
          </div>
        </div>
      </div>
    </div>
  )
}


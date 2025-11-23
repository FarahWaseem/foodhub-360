import { useState } from 'react'
import { Save, Globe, Bell, Shield, Database, Mail } from 'lucide-react'
import toast from 'react-hot-toast'

const Settings = () => {
  const [settings, setSettings] = useState({
    general: {
      siteName: 'FoodHub 360',
      siteDescription: 'منصة طلب الطعام الشاملة',
      contactEmail: 'info@foodhub360.com',
      supportPhone: '+966 50 123 4567',
      language: 'ar',
      currency: 'SAR',
      timezone: 'Asia/Riyadh',
    },
    notifications: {
      emailNotifications: true,
      smsNotifications: true,
      pushNotifications: true,
      orderUpdates: true,
      promotionalEmails: false,
    },
    payment: {
      enableCash: true,
      enableCreditCard: true,
      enableDebitCard: true,
      enableMobileWallet: true,
      taxRate: 15,
      deliveryFee: 5,
    },
    security: {
      requireEmailVerification: true,
      requirePhoneVerification: false,
      enableTwoFactor: false,
      sessionTimeout: 30,
      passwordMinLength: 8,
    },
  })

  const handleSave = (section: string) => {
    toast.success(`تم حفظ إعدادات ${section} بنجاح`)
  }

  return (
    <div className="space-y-6">
      {/* General Settings */}
      <div className="bg-white rounded-lg shadow">
        <div className="p-6 border-b flex items-center gap-3">
          <Globe className="text-red-600" size={24} />
          <h3 className="text-lg font-bold text-gray-800">الإعدادات العامة</h3>
        </div>
        <div className="p-6 space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">
                اسم الموقع
              </label>
              <input
                type="text"
                value={settings.general.siteName}
                onChange={(e) =>
                  setSettings({
                    ...settings,
                    general: { ...settings.general, siteName: e.target.value },
                  })
                }
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-red-500"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">
                البريد الإلكتروني للتواصل
              </label>
              <input
                type="email"
                value={settings.general.contactEmail}
                onChange={(e) =>
                  setSettings({
                    ...settings,
                    general: { ...settings.general, contactEmail: e.target.value },
                  })
                }
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-red-500"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">
                رقم الدعم
              </label>
              <input
                type="tel"
                value={settings.general.supportPhone}
                onChange={(e) =>
                  setSettings({
                    ...settings,
                    general: { ...settings.general, supportPhone: e.target.value },
                  })
                }
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-red-500"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">اللغة</label>
              <select
                value={settings.general.language}
                onChange={(e) =>
                  setSettings({
                    ...settings,
                    general: { ...settings.general, language: e.target.value },
                  })
                }
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-red-500"
              >
                <option value="ar">العربية</option>
                <option value="en">English</option>
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">العملة</label>
              <select
                value={settings.general.currency}
                onChange={(e) =>
                  setSettings({
                    ...settings,
                    general: { ...settings.general, currency: e.target.value },
                  })
                }
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-red-500"
              >
                <option value="SAR">ريال سعودي (SAR)</option>
                <option value="USD">دولار أمريكي (USD)</option>
                <option value="EUR">يورو (EUR)</option>
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">
                المنطقة الزمنية
              </label>
              <select
                value={settings.general.timezone}
                onChange={(e) =>
                  setSettings({
                    ...settings,
                    general: { ...settings.general, timezone: e.target.value },
                  })
                }
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-red-500"
              >
                <option value="Asia/Riyadh">الرياض</option>
                <option value="Asia/Dubai">دبي</option>
                <option value="Africa/Cairo">القاهرة</option>
              </select>
            </div>
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-2">
              وصف الموقع
            </label>
            <textarea
              value={settings.general.siteDescription}
              onChange={(e) =>
                setSettings({
                  ...settings,
                  general: { ...settings.general, siteDescription: e.target.value },
                })
              }
              rows={3}
              className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-red-500"
            />
          </div>
          <button
            onClick={() => handleSave('الإعدادات العامة')}
            className="flex items-center gap-2 bg-red-600 text-white px-4 py-2 rounded-lg hover:bg-red-700 transition"
          >
            <Save size={20} />
            <span>حفظ التغييرات</span>
          </button>
        </div>
      </div>

      {/* Notification Settings */}
      <div className="bg-white rounded-lg shadow">
        <div className="p-6 border-b flex items-center gap-3">
          <Bell className="text-blue-600" size={24} />
          <h3 className="text-lg font-bold text-gray-800">إعدادات الإشعارات</h3>
        </div>
        <div className="p-6 space-y-4">
          <div className="space-y-3">
            {[
              { key: 'emailNotifications', label: 'إشعارات البريد الإلكتروني' },
              { key: 'smsNotifications', label: 'إشعارات الرسائل النصية' },
              { key: 'pushNotifications', label: 'الإشعارات الفورية' },
              { key: 'orderUpdates', label: 'تحديثات الطلبات' },
              { key: 'promotionalEmails', label: 'رسائل العروض الترويجية' },
            ].map((item) => (
              <div key={item.key} className="flex items-center justify-between">
                <label className="text-gray-700">{item.label}</label>
                <input
                  type="checkbox"
                  checked={
                    settings.notifications[item.key as keyof typeof settings.notifications]
                  }
                  onChange={(e) =>
                    setSettings({
                      ...settings,
                      notifications: {
                        ...settings.notifications,
                        [item.key]: e.target.checked,
                      },
                    })
                  }
                  className="w-5 h-5 text-red-600 rounded focus:ring-red-500"
                />
              </div>
            ))}
          </div>
          <button
            onClick={() => handleSave('إعدادات الإشعارات')}
            className="flex items-center gap-2 bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 transition"
          >
            <Save size={20} />
            <span>حفظ التغييرات</span>
          </button>
        </div>
      </div>

      {/* Payment Settings */}
      <div className="bg-white rounded-lg shadow">
        <div className="p-6 border-b flex items-center gap-3">
          <Database className="text-green-600" size={24} />
          <h3 className="text-lg font-bold text-gray-800">إعدادات الدفع</h3>
        </div>
        <div className="p-6 space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="space-y-3">
              <h4 className="font-medium text-gray-800">طرق الدفع المتاحة</h4>
              {[
                { key: 'enableCash', label: 'الدفع نقداً' },
                { key: 'enableCreditCard', label: 'بطاقة الائتمان' },
                { key: 'enableDebitCard', label: 'بطاقة الخصم' },
                { key: 'enableMobileWallet', label: 'المحفظة الإلكترونية' },
              ].map((item) => (
                <div key={item.key} className="flex items-center justify-between">
                  <label className="text-gray-700">{item.label}</label>
                  <input
                    type="checkbox"
                    checked={settings.payment[item.key as keyof typeof settings.payment] as boolean}
                    onChange={(e) =>
                      setSettings({
                        ...settings,
                        payment: {
                          ...settings.payment,
                          [item.key]: e.target.checked,
                        },
                      })
                    }
                    className="w-5 h-5 text-green-600 rounded focus:ring-green-500"
                  />
                </div>
              ))}
            </div>
            <div className="space-y-3">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  نسبة الضريبة (%)
                </label>
                <input
                  type="number"
                  min="0"
                  max="100"
                  value={settings.payment.taxRate}
                  onChange={(e) =>
                    setSettings({
                      ...settings,
                      payment: { ...settings.payment, taxRate: parseFloat(e.target.value) },
                    })
                  }
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500"
                />
              </div>
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  رسوم التوصيل الافتراضية ($)
                </label>
                <input
                  type="number"
                  min="0"
                  step="0.01"
                  value={settings.payment.deliveryFee}
                  onChange={(e) =>
                    setSettings({
                      ...settings,
                      payment: {
                        ...settings.payment,
                        deliveryFee: parseFloat(e.target.value),
                      },
                    })
                  }
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-500"
                />
              </div>
            </div>
          </div>
          <button
            onClick={() => handleSave('إعدادات الدفع')}
            className="flex items-center gap-2 bg-green-600 text-white px-4 py-2 rounded-lg hover:bg-green-700 transition"
          >
            <Save size={20} />
            <span>حفظ التغييرات</span>
          </button>
        </div>
      </div>

      {/* Security Settings */}
      <div className="bg-white rounded-lg shadow">
        <div className="p-6 border-b flex items-center gap-3">
          <Shield className="text-purple-600" size={24} />
          <h3 className="text-lg font-bold text-gray-800">إعدادات الأمان</h3>
        </div>
        <div className="p-6 space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="space-y-3">
              {[
                { key: 'requireEmailVerification', label: 'التحقق من البريد الإلكتروني' },
                { key: 'requirePhoneVerification', label: 'التحقق من رقم الهاتف' },
                { key: 'enableTwoFactor', label: 'المصادقة الثنائية' },
              ].map((item) => (
                <div key={item.key} className="flex items-center justify-between">
                  <label className="text-gray-700">{item.label}</label>
                  <input
                    type="checkbox"
                    checked={
                      settings.security[item.key as keyof typeof settings.security] as boolean
                    }
                    onChange={(e) =>
                      setSettings({
                        ...settings,
                        security: {
                          ...settings.security,
                          [item.key]: e.target.checked,
                        },
                      })
                    }
                    className="w-5 h-5 text-purple-600 rounded focus:ring-purple-500"
                  />
                </div>
              ))}
            </div>
            <div className="space-y-3">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  انتهاء الجلسة (دقيقة)
                </label>
                <input
                  type="number"
                  min="5"
                  max="120"
                  value={settings.security.sessionTimeout}
                  onChange={(e) =>
                    setSettings({
                      ...settings,
                      security: {
                        ...settings.security,
                        sessionTimeout: parseInt(e.target.value),
                      },
                    })
                  }
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-purple-500"
                />
              </div>
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  الحد الأدنى لطول كلمة المرور
                </label>
                <input
                  type="number"
                  min="6"
                  max="20"
                  value={settings.security.passwordMinLength}
                  onChange={(e) =>
                    setSettings({
                      ...settings,
                      security: {
                        ...settings.security,
                        passwordMinLength: parseInt(e.target.value),
                      },
                    })
                  }
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-purple-500"
                />
              </div>
            </div>
          </div>
          <button
            onClick={() => handleSave('إعدادات الأمان')}
            className="flex items-center gap-2 bg-purple-600 text-white px-4 py-2 rounded-lg hover:bg-purple-700 transition"
          >
            <Save size={20} />
            <span>حفظ التغييرات</span>
          </button>
        </div>
      </div>
    </div>
  )
}

export default Settings


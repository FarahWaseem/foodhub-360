# FoodHub 360 Frontend

واجهة المستخدم لمنصة FoodHub 360 - منصة طلب الطعام الشاملة

## 🚀 التقنيات المستخدمة

- **React 18** - مكتبة بناء واجهات المستخدم
- **TypeScript** - لغة البرمجة
- **Vite** - أداة البناء السريعة
- **Tailwind CSS** - إطار عمل التنسيقات
- **React Router** - التنقل بين الصفحات
- **Zustand** - إدارة الحالة (State Management)
- **Axios** - HTTP Client
- **React Hook Form** - إدارة النماذج
- **React Hot Toast** - الإشعارات
- **Lucide React** - الأيقونات
- **date-fns** - معالجة التواريخ

## 📋 المتطلبات

- Node.js 18 أو أحدث
- npm أو yarn

## 🛠️ التثبيت والتشغيل

### 1. تثبيت الاعتماديات

```bash
npm install
```

### 2. إعداد متغيرات البيئة

قم بإنشاء ملف `.env` في المجلد الجذري:

```env
VITE_API_URL=http://localhost:8081
VITE_ORDER_SERVICE_URL=http://localhost:8083
```

### 3. تشغيل التطبيق في وضع التطوير

```bash
npm run dev
```

سيعمل التطبيق على `http://localhost:3000`

### 4. بناء التطبيق للإنتاج

```bash
npm run build
```

### 5. معاينة البناء

```bash
npm run preview
```

## 🐳 Docker

### بناء صورة Docker

```bash
docker build -t foodhub-360-frontend .
```

### تشغيل الحاوية

```bash
docker run -p 80:80 foodhub-360-frontend
```

## 📁 هيكل المشروع

```
src/
├── api/              # API clients
│   ├── client.ts     # Axios instances
│   ├── auth.ts       # Auth API
│   └── orders.ts     # Orders API
├── components/       # مكونات مشتركة
│   ├── Layout.tsx
│   ├── Navbar.tsx
│   ├── Footer.tsx
│   └── ProtectedRoute.tsx
├── pages/            # صفحات التطبيق
│   ├── Home.tsx
│   ├── Login.tsx
│   ├── Register.tsx
│   ├── Restaurants.tsx
│   ├── RestaurantDetails.tsx
│   ├── Cart.tsx
│   ├── Checkout.tsx
│   ├── Orders.tsx
│   ├── OrderTracking.tsx
│   └── Profile.tsx
├── store/            # Zustand stores
│   ├── authStore.ts
│   └── cartStore.ts
├── types/            # TypeScript types
│   └── index.ts
├── App.tsx          # المكون الرئيسي
├── main.tsx         # نقطة الدخول
└── index.css        # الأنماط العامة
```

## 🎯 الميزات

### ✅ تم تنفيذها

- 🔐 نظام تسجيل الدخول والتسجيل
- 🏪 عرض المطاعم والقوائم
- 🛒 سلة التسوق
- 📦 إتمام الطلب
- 📍 تتبع الطلبات
- 👤 الملف الشخصي
- 🎁 نقاط الولاء
- 📱 تصميم متجاوب

### 🚧 قيد التطوير

- 🔍 البحث المتقدم
- ⭐ التقييمات والمراجعات
- 💳 بوابات الدفع المتعددة
- 🔔 الإشعارات الفورية
- 🌍 تعدد اللغات

## 🔗 الاتصال مع الخدمات الخلفية

يتواصل التطبيق مع الخدمات التالية:

- **Customer Service**: `http://localhost:8081`
  - التسجيل وتسجيل الدخول
  - إدارة الملف الشخصي
  - إدارة العناوين

- **Order Service**: `http://localhost:8083`
  - إنشاء الطلبات
  - تتبع الطلبات
  - إدارة الطلبات

## 🎨 التخصيص

### الألوان الأساسية

يمكن تخصيص الألوان من ملف `tailwind.config.js`:

```js
colors: {
  primary: {
    // ألوان العلامة التجارية
  },
  secondary: {
    // ألوان ثانوية
  },
}
```

## 📝 ملاحظات

- التطبيق يستخدم RTL (Right-to-Left) بشكل افتراضي
- جميع البيانات حالياً تجريبية (mock data)
- يتطلب التطبيق تشغيل الخدمات الخلفية للعمل بشكل كامل

## 🤝 المساهمة

نرحب بالمساهمات! يرجى اتباع الخطوات التالية:

1. Fork المشروع
2. إنشاء فرع للميزة (`git checkout -b feature/AmazingFeature`)
3. Commit التغييرات (`git commit -m 'Add some AmazingFeature'`)
4. Push للفرع (`git push origin feature/AmazingFeature`)
5. فتح Pull Request

## 📄 الترخيص

هذا المشروع مرخص تحت رخصة MIT

## 👥 الفريق

تم تطويره بواسطة فريق FoodHub 360

---

**بالتوفيق في استخدام التطبيق! 🎉**


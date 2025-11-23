# دليل تشغيل Restaurant Service 🍕

## نظرة عامة

تم بنجاح إنشاء **Restaurant Service** - خدمة متكاملة لإدارة المطاعم والقوائم والأصناف!

---

## 🚀 التشغيل السريع

### الطريقة 1: استخدام Docker Compose (موصى بها)

#### الخطوة 1: الانتقال إلى مجلد المشروع
```bash
cd foodhub-360
```

#### الخطوة 2: تشغيل جميع الخدمات
```bash
docker-compose up -d
```

سيتم تشغيل:
- MongoDB (قاعدة البيانات)
- Redis (التخزين المؤقت)
- Eureka Server (Service Discovery)
- Customer Service
- Order Service
- **Restaurant Service** ← الخدمة الجديدة

#### الخطوة 3: التحقق من التشغيل
```bash
curl http://localhost:8083/api/restaurant/actuator/health
```

النتيجة المتوقعة:
```json
{
  "status": "UP"
}
```

#### الخطوة 4: الوصول إلى واجهة Swagger
افتح المتصفح:
```
http://localhost:8083/api/restaurant/swagger-ui.html
```

---

### الطريقة 2: التشغيل المحلي (للتطوير)

#### 1. تشغيل MongoDB
```bash
docker run -d -p 27017:27017 --name mongodb \
  -e MONGO_INITDB_ROOT_USERNAME=foodhub \
  -e MONGO_INITDB_ROOT_PASSWORD=foodhub123 \
  mongo:7.0
```

#### 2. تشغيل Redis
```bash
docker run -d -p 6379:6379 --name redis redis:7-alpine
```

#### 3. تشغيل Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
```

#### 4. تشغيل Restaurant Service
```bash
cd restaurant-service
mvn spring-boot:run
```

---

## 📋 الميزات المتاحة

### 1. إدارة المطاعم ✅
- إضافة مطعم جديد
- عرض جميع المطاعم
- البحث عن المطاعم
- التصفية حسب المدينة أو نوع المطبخ
- تعديل بيانات المطعم
- تفعيل/تعطيل المطعم

### 2. إدارة التصنيفات (Categories) ✅
- إضافة تصنيف جديد (مثل: بيتزا، مشروبات، حلويات)
- عرض التصنيفات
- ترتيب التصنيفات
- تعديل وحذف التصنيفات

### 3. إدارة الأصناف (Menu Items) ✅
- إضافة صنف جديد
- تحديد السعر والخيارات
- إضافة صور متعددة
- تحديد المعلومات الغذائية
- إضافة خيارات (Small, Medium, Large)
- إضافة إضافات (Extra Cheese, Olives)
- البحث والتصفية المتقدمة

### 4. إدارة الفروع ✅
- إضافة فروع للمطاعم
- تحديد موقع كل فرع
- ساعات عمل مختلفة لكل فرع

### 5. رفع الصور ✅
- رفع صور للمطاعم
- رفع صور للأصناف
- رفع صور للتصنيفات
- حد أقصى للحجم: 10MB
- الصيغ المدعومة: JPG, PNG, GIF, WebP

---

## 🧪 اختبار الخدمة

### مثال 1: إضافة مطعم جديد

```bash
curl -X POST http://localhost:8083/api/restaurant/restaurants \
  -H "Content-Type: application/json" \
  -d '{
    "name": "مطعم البيتزا الإيطالية",
    "description": "أفضل بيتزا في المدينة!",
    "ownerId": "owner123",
    "cuisineTypes": ["إيطالي", "بيتزا"],
    "phoneNumber": "+966501234567",
    "email": "info@italianpizza.com",
    "address": {
      "street": "شارع الملك فهد",
      "city": "الرياض",
      "state": "الرياض",
      "zipCode": "12345",
      "country": "السعودية",
      "latitude": 24.7136,
      "longitude": 46.6753
    },
    "operatingHours": {
      "monday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "tuesday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "wednesday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "thursday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "friday": {"isOpen": true, "openTime": "14:00", "closeTime": "23:00"},
      "saturday": {"isOpen": true, "openTime": "10:00", "closeTime": "23:00"},
      "sunday": {"isOpen": true, "openTime": "10:00", "closeTime": "22:00"}
    },
    "minimumOrder": 25.0,
    "deliveryFee": 5.0,
    "estimatedDeliveryTime": 30,
    "acceptsOnlinePayment": true,
    "acceptsCashOnDelivery": true,
    "tags": ["توصيل سريع", "مناسب للعائلات"]
  }'
```

### مثال 2: إضافة تصنيف

```bash
curl -X POST http://localhost:8083/api/restaurant/categories \
  -H "Content-Type: application/json" \
  -d '{
    "restaurantId": "معرف_المطعم_من_الخطوة_السابقة",
    "name": "بيتزا",
    "description": "بيتزا إيطالية أصلية",
    "displayOrder": 1
  }'
```

### مثال 3: إضافة صنف

```bash
curl -X POST http://localhost:8083/api/restaurant/menu-items \
  -H "Content-Type: application/json" \
  -d '{
    "restaurantId": "معرف_المطعم",
    "categoryId": "معرف_التصنيف",
    "name": "بيتزا مارجريتا",
    "description": "بيتزا كلاسيكية مع الطماطم والموزاريلا والريحان",
    "price": 45.00,
    "isVegetarian": true,
    "preparationTime": 15,
    "variants": [
      {"id": "v1", "name": "صغيرة", "price": 35.00, "isAvailable": true},
      {"id": "v2", "name": "وسط", "price": 45.00, "isAvailable": true},
      {"id": "v3", "name": "كبيرة", "price": 55.00, "isAvailable": true}
    ],
    "addOns": [
      {"id": "a1", "name": "جبن إضافي", "price": 5.0, "isAvailable": true},
      {"id": "a2", "name": "زيتون", "price": 3.0, "isAvailable": true},
      {"id": "a3", "name": "فطر", "price": 4.0, "isAvailable": true}
    ]
  }'
```

### مثال 4: البحث عن مطاعم

```bash
# البحث بالاسم
curl "http://localhost:8083/api/restaurant/restaurants/search?name=بيتزا"

# التصفية حسب المدينة
curl http://localhost:8083/api/restaurant/restaurants/city/الرياض

# التصفية حسب نوع المطبخ
curl "http://localhost:8083/api/restaurant/restaurants/cuisine?cuisineTypes=إيطالي"
```

### مثال 5: رفع صورة

```bash
curl -X POST http://localhost:8083/api/restaurant/uploads \
  -F "file=@/path/to/pizza-image.jpg"
```

النتيجة:
```json
{
  "fileName": "abc123-def456.jpg",
  "fileUrl": "/api/restaurant/uploads/abc123-def456.jpg",
  "message": "File uploaded successfully"
}
```

---

## 📊 الوصول إلى الواجهات

### واجهة Swagger (لاختبار الـ APIs)
```
http://localhost:8083/api/restaurant/swagger-ui.html
```

### Health Check (للتحقق من حالة الخدمة)
```
http://localhost:8083/api/restaurant/actuator/health
```

### Eureka Dashboard (لرؤية الخدمات المسجلة)
```
http://localhost:8761
```

---

## 🔍 العمليات الشائعة

### 1. عرض جميع المطاعم النشطة
```bash
curl http://localhost:8083/api/restaurant/restaurants
```

### 2. عرض قائمة مطعم معين
```bash
curl http://localhost:8083/api/restaurant/menu-items/restaurant/{restaurantId}/available
```

### 3. عرض الأصناف النباتية
```bash
curl http://localhost:8083/api/restaurant/menu-items/restaurant/{restaurantId}/vegetarian
```

### 4. التصفية حسب السعر
```bash
curl "http://localhost:8083/api/restaurant/menu-items/restaurant/{restaurantId}/price-range?minPrice=20&maxPrice=50"
```

### 5. تفعيل/تعطيل مطعم
```bash
curl -X PATCH http://localhost:8083/api/restaurant/restaurants/{restaurantId}/toggle-status
```

---

## 🛠️ حل المشاكل الشائعة

### المنفذ (Port) مستخدم بالفعل

إذا كان المنفذ 8083 مستخدم:

**Windows:**
```cmd
netstat -ano | findstr :8083
taskkill /PID <رقم_العملية> /F
```

**Mac/Linux:**
```bash
lsof -i :8083
kill -9 <رقم_العملية>
```

### MongoDB لا يعمل

```bash
# التحقق
docker ps | grep mongodb

# إعادة التشغيل
docker start mongodb
```

### Redis لا يعمل

```bash
# التحقق
docker ps | grep redis

# إعادة التشغيل
docker start redis
```

### الخدمة غير مسجلة في Eureka

1. تأكد من تشغيل Eureka Server على المنفذ 8761
2. افتح `http://localhost:8761`
3. ابحث عن "RESTAURANT-SERVICE"
4. انتظر 30-60 ثانية للتسجيل

---

## 📚 الملفات المرجعية

### للمطورين
1. **README.md** - التوثيق الكامل (بالإنجليزية)
2. **RESTAURANT_SERVICE_IMPLEMENTATION.md** - التقرير التقني
3. **RESTAURANT_SERVICE_QUICK_START.md** - دليل البداية السريعة
4. **RESTAURANT_SERVICE_SUMMARY.md** - الملخص التنفيذي

### للمستخدمين
- **دليل_تشغيل_Restaurant_Service.md** - هذا الملف (بالعربية)

---

## 🎯 الخطوات التالية

### بعد التشغيل:
1. ✅ تأكد من تشغيل الخدمة
2. ✅ افتح Swagger UI
3. ✅ أنشئ مطعم تجريبي
4. ✅ أضف تصنيفات وأصناف
5. ✅ ارفع الصور
6. ✅ جرب البحث والتصفية

### للتطوير:
1. إضافة بيانات تجريبية
2. ربط Frontend
3. إضافة اختبارات
4. إضافة لوحة تحكم للإدارة

---

## 📞 الدعم

### في حالة وجود مشاكل:
1. راجع الـ logs: `logs/restaurant-service.log`
2. تحقق من تشغيل MongoDB و Redis
3. راجع Swagger للتأكد من صيغة الطلبات
4. تحقق من تسجيل الخدمة في Eureka

### موارد مفيدة:
- Swagger UI للاختبار التفاعلي
- README.md للتفاصيل التقنية
- Docker logs للأخطاء

---

## ✨ نصائح مهمة

1. **استخدم Swagger UI**: أسهل طريقة لاختبار الـ APIs
2. **احفظ الـ IDs**: ستحتاجها عند إضافة التصنيفات والأصناف
3. **رفع الصور أولاً**: ثم استخدم URL الناتج في بيانات المطعم/الصنف
4. **تحقق من Health**: دائماً قبل البدء في الاختبار

---

## 🎉 تهانينا!

لديك الآن خدمة Restaurant Service كاملة ومتكاملة مع:

- ✅ 45 API endpoint
- ✅ إدارة كاملة للمطاعم والقوائم
- ✅ نظام رفع الصور
- ✅ التخزين المؤقت (Caching)
- ✅ الأمان (Security)
- ✅ التوثيق الكامل
- ✅ Docker support
- ✅ جاهز للاستخدام!

---

**الحالة**: ✅ **مكتمل وجاهز للاستخدام**  
**المنفذ**: 8083  
**المسار**: `/api/restaurant`  
**التاريخ**: 23 نوفمبر 2024

---

**بالتوفيق! 🚀🍕📱**


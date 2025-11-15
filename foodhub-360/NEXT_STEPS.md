# الخطوات التالية - FoodHub 360

## 🎯 الخطوات الموصى بها بالترتيب:

### 1. ✅ اختبار البناء (Build Test)
**الهدف**: التأكد من أن المشروع يبني بدون أخطاء

```bash
# اختبار بناء Customer Service
cd foodhub-360/customer-service
mvn clean package -DskipTests

# اختبار بناء Order Service  
cd ../order-service
mvn clean package -DskipTests

# اختبار بناء Eureka Server
cd ../eureka-server
mvn clean package -DskipTests
```

**ما يجب التحقق منه:**
- ✅ لا توجد أخطاء في التجميع
- ✅ JAR files تم إنشاؤها بنجاح
- ✅ جميع الـ dependencies موجودة

---

### 2. 🐳 اختبار Docker Build
**الهدف**: التأكد من أن Dockerfiles تعمل بشكل صحيح

```bash
# من المجلد الرئيسي
cd foodhub-360

# بناء Eureka Server image
docker build -t foodhub-eureka-server ./eureka-server

# بناء Customer Service image
docker build -t foodhub-customer-service ./customer-service

# بناء Order Service image
docker build -t foodhub-order-service ./order-service
```

**ما يجب التحقق منه:**
- ✅ Images تم بناؤها بنجاح
- ✅ لا توجد أخطاء في Docker build

---

### 3. 🚀 اختبار Docker Compose (الطريقة الكاملة)
**الهدف**: تشغيل النظام بالكامل باستخدام Docker

```bash
# من المجلد الرئيسي (حيث يوجد docker-compose.yml)
docker-compose up --build
```

**ما يجب التحقق منه:**
- ✅ جميع الخدمات تبدأ بنجاح
- ✅ Eureka Dashboard يعمل: http://localhost:8761
- ✅ Customer Service health: http://localhost:8081/actuator/health
- ✅ Order Service health: http://localhost:8083/actuator/health

---

### 4. 🧪 اختبار الـ APIs
**الهدف**: التأكد من أن جميع الـ endpoints تعمل

#### 4.1 اختبار Customer Service

```bash
# إنشاء عميل جديد
curl -X POST http://localhost:8081/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ahmad Mohammed",
    "email": "ahmad@example.com",
    "phone": "+972599123456",
    "password": "password123",
    "addresses": [{
      "type": "HOME",
      "street": "Palestine Street 123",
      "city": "Gaza"
    }]
  }'

# جلب العميل (استخدم customerId من الاستجابة السابقة)
curl http://localhost:8081/api/customers/{customerId}

# تحديث نقاط الولاء
curl -X PUT "http://localhost:8081/api/customers/{customerId}/loyalty?points=50"
```

#### 4.2 اختبار Order Service

```bash
# إنشاء طلب جديد (استخدم customerId من الخطوة السابقة)
curl -X POST http://localhost:8083/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "{customerId}",
    "restaurantId": "rest-001",
    "branchId": "branch-001",
    "items": [{
      "itemId": "item-001",
      "name": "Grilled Chicken",
      "quantity": 2,
      "unitPrice": 25.00
    }],
    "deliveryAddress": {
      "street": "Palestine Street 123",
      "city": "Gaza",
      "phone": "+972599123456"
    },
    "paymentMethod": "CREDIT_CARD"
  }'

# جلب الطلب (استخدم orderId من الاستجابة السابقة)
curl http://localhost:8083/api/orders/{orderId}

# تحديث حالة الطلب
curl -X PUT "http://localhost:8083/api/orders/{orderId}/status?status=CONFIRMED&note=Order confirmed"
```

---

### 5. 🎨 اختبار GraphQL
**الهدف**: التأكد من أن GraphQL يعمل

#### 5.1 Customer Service GraphQL
- افتح المتصفح: http://localhost:8081/graphiql
- جرب هذا الـ query:
```graphql
query {
  customer(customerId: "{customerId}") {
    customerId
    name
    email
    loyaltyPoints
    membershipLevel
  }
}
```

#### 5.2 Order Service GraphQL
- افتح المتصفح: http://localhost:8083/graphiql
- جرب هذا الـ query:
```graphql
query {
  order(orderId: "{orderId}") {
    orderId
    status
    total
    items {
      name
      quantity
      totalPrice
    }
  }
}
```

---

### 6. ⚡ اختبار Redis Caching
**الهدف**: التأكد من أن Redis يعمل ويستخدم للـ caching

```bash
# الاتصال بـ Redis
docker exec -it foodhub360-redis-1 redis-cli

# في Redis CLI، تحقق من المفاتيح المخزنة
KEYS *

# اخرج من Redis
exit
```

**ما يجب التحقق منه:**
- ✅ عند جلب customer/order لأول مرة، يتم حفظه في Redis
- ✅ عند جلب نفس customer/order مرة أخرى، يتم جلبها من Redis (أسرع)

---

### 7. 🔍 اختبار gRPC
**الهدف**: التأكد من أن gRPC يعمل بين الخدمات

يمكنك استخدام أداة مثل [grpcurl](https://github.com/fullstorydev/grpcurl):

```bash
# تثبيت grpcurl (إذا لم يكن مثبتاً)
# Windows: choco install grpcurl
# Mac: brew install grpcurl
# Linux: go install github.com/fullstorydev/grpcurl/cmd/grpcurl@latest

# اختبار gRPC في Customer Service
grpcurl -plaintext localhost:9090 list
grpcurl -plaintext -d '{"customerId": "{customerId}"}' \
  localhost:9090 com.foodhub.customer.grpc.CustomerService/getCustomer
```

---

### 8. 📊 مراقبة Eureka Dashboard
**الهدف**: التأكد من أن جميع الخدمات مسجلة في Eureka

1. افتح المتصفح: http://localhost:8761
2. تحقق من:
   - ✅ `CUSTOMER-SERVICE` مسجل ويعمل
   - ✅ `ORDER-SERVICE` مسجل ويعمل
   - ✅ الحالة (Status) هي `UP` لكلا الخدمتين

---

## 🐛 حل المشاكل الشائعة:

### مشكلة: الخدمات لا تبدأ
- تحقق من أن Docker يعمل
- تحقق من أن المنافذ غير مستخدمة (8081, 8083, 8761, 5432, 27017, 6379)
- تحقق من الـ logs: `docker-compose logs [service-name]`

### مشكلة: Redis لا يعمل
- تحقق من أن Redis container يعمل: `docker ps`
- تحقق من الاتصال: `docker exec -it foodhub360-redis-1 redis-cli ping`

### مشكلة: الخدمات لا تسجل في Eureka
- تأكد من أن Eureka Server يعمل أولاً
- تحقق من `application.yml` - يجب أن يكون `defaultZone` صحيح
- انتظر بضع ثوانٍ حتى تسجل الخدمات

### مشكلة: gRPC لا يعمل
- تحقق من أن Customer Service يعمل على port 9090
- تحقق من `application.yml` في Order Service - gRPC client configuration

---

## ✅ Checklist النهائي:

- [ ] المشروع يبني بدون أخطاء
- [ ] Docker images تم بناؤها بنجاح
- [ ] Docker Compose يعمل وكل الخدمات تعمل
- [ ] REST APIs تعمل (Customer و Order)
- [ ] GraphQL يعمل في كلا الخدمتين
- [ ] Redis يعمل ويستخدم للـ caching
- [ ] gRPC يعمل بين الخدمات
- [ ] Eureka Dashboard يظهر جميع الخدمات
- [ ] جميع الاختبارات (Tests) تمر بنجاح

---

## 🎓 الخطوات التالية المتقدمة (اختيارية):

1. **إضافة Monitoring**: استخدام Prometheus و Grafana
2. **إضافة Logging**: استخدام ELK Stack (Elasticsearch, Logstash, Kibana)
3. **إضافة API Gateway**: استخدام Spring Cloud Gateway
4. **تحسين Security**: إضافة JWT authentication
5. **إضافة CI/CD**: استخدام GitHub Actions أو Jenkins
6. **إضافة Load Testing**: استخدام JMeter أو Gatling

---

**ملاحظة**: إذا واجهت أي مشاكل، راجع `IMPLEMENTATION_REPORT.md` أو تحقق من الـ logs في Docker.


# Docker Setup Guide - FoodHub 360

## 📋 نظرة عامة

هذا الدليل يشرح كيفية استخدام Docker و Docker Compose لتشغيل مشروع FoodHub 360.

---

## 🚀 البدء السريع

### 1. التطوير المحلي (Development)

```bash
# نسخ ملف البيئة
cp env.example .env

# تعديل المتغيرات حسب الحاجة (اختياري)
# nano .env

# تشغيل جميع الخدمات
docker-compose up -d

# عرض السجلات
docker-compose logs -f

# إيقاف جميع الخدمات
docker-compose down
```

### 2. الإنتاج (Production)

```bash
# نسخ ملف البيئة
cp env.example .env

# تعديل المتغيرات للإنتاج (مهم!)
# nano .env
# تأكد من تغيير كلمات المرور والقيم الافتراضية

# تشغيل مع إعدادات الإنتاج
docker-compose -f docker-compose.yml -f docker-compose.prod.yml up -d

# عرض السجلات
docker-compose -f docker-compose.yml -f docker-compose.prod.yml logs -f
```

---

## 📁 هيكل الملفات

```
.
├── docker-compose.yml          # إعدادات التطوير
├── docker-compose.prod.yml     # إعدادات الإنتاج (overrides)
├── env.example                 # مثال على متغيرات البيئة
└── foodhub-360/
    ├── eureka-server/
    │   └── Dockerfile
    ├── customer-service/
    │   └── Dockerfile
    └── order-service/
        └── Dockerfile
```

---

## 🔧 متغيرات البيئة

### قاعدة البيانات (PostgreSQL)
- `POSTGRES_DB`: اسم قاعدة البيانات (افتراضي: customer_db)
- `POSTGRES_USER`: اسم المستخدم (افتراضي: postgres)
- `POSTGRES_PASSWORD`: كلمة المرور (**يجب تغييرها في الإنتاج**)
- `POSTGRES_PORT`: المنفذ (افتراضي: 5432)

### MongoDB
- `MONGO_DB`: اسم قاعدة البيانات (افتراضي: order_db)
- `MONGO_ROOT_USERNAME`: اسم المستخدم الجذر (للإنتاج)
- `MONGO_ROOT_PASSWORD`: كلمة مرور الجذر (**للإنتاج**)
- `MONGODB_PORT`: المنفذ (افتراضي: 27017)

### Redis
- `REDIS_PASSWORD`: كلمة مرور Redis (اختياري، **مستحسن في الإنتاج**)
- `REDIS_PORT`: المنفذ (افتراضي: 6379)

### الخدمات
- `EUREKA_PORT`: منفذ Eureka Server (افتراضي: 8761)
- `CUSTOMER_SERVICE_PORT`: منفذ Customer Service (افتراضي: 8081)
- `ORDER_SERVICE_PORT`: منفذ Order Service (افتراضي: 8083)

### الأمان
- `JWT_SECRET`: مفتاح JWT (**يجب تغييرها في الإنتاج**)
- `JASYPT_ENCRYPTOR_PASSWORD`: مفتاح التشفير (**يجب تغييرها في الإنتاج**)

### Java
- `JAVA_OPTS`: خيارات JVM (افتراضي: -Xmx512m -Xms256m)

---

## 🐳 Dockerfiles

جميع Dockerfiles تستخدم **Multi-stage builds** لتحسين الأداء وتقليل حجم الصور:

### المميزات:
- ✅ **Multi-stage builds**: فصل مرحلة البناء عن التشغيل
- ✅ **أسماء JAR ديناميكية**: تعمل مع أي اسم JAR (SNAPSHOT, versioned, etc.)
- ✅ **Health checks**: فحوصات صحية مدمجة
- ✅ **Non-root user**: تشغيل كـ non-root للأمان
- ✅ **Layer caching**: تحسين سرعة البناء

### بناء الصور يدوياً:

```bash
# Eureka Server
docker build -t foodhub-eureka-server ./foodhub-360/eureka-server

# Customer Service
docker build -t foodhub-customer-service ./foodhub-360/customer-service

# Order Service
docker build -t foodhub-order-service ./foodhub-360/order-service
```

---

## 📊 Health Checks

جميع الخدمات تحتوي على health checks:

### قاعدة البيانات
- **PostgreSQL**: `pg_isready`
- **MongoDB**: `mongosh ping`
- **Redis**: `redis-cli ping`

### الخدمات
- **Eureka Server**: `http://localhost:8761/actuator/health`
- **Customer Service**: `http://localhost:8081/actuator/health`
- **Order Service**: `http://localhost:8083/actuator/health`

### فحص الحالة:

```bash
# فحص حالة جميع الخدمات
docker-compose ps

# فحص حالة خدمة محددة
docker inspect --format='{{.State.Health.Status}}' foodhub-customer-service
```

---

## 💾 Volume Management

### Volumes المتاحة:

1. **postgres_data**: بيانات PostgreSQL
2. **postgres_backup**: نسخ احتياطية PostgreSQL
3. **mongo_data**: بيانات MongoDB
4. **mongo_backup**: نسخ احتياطية MongoDB
5. **mongo_config**: إعدادات MongoDB
6. **redis_data**: بيانات Redis (مع AOF persistence)
7. **redis_backup**: نسخ احتياطية Redis

### إدارة Volumes:

```bash
# عرض جميع Volumes
docker volume ls

# عرض تفاصيل Volume
docker volume inspect foodhub360_postgres_data

# حذف Volume (⚠️ يحذف البيانات!)
docker volume rm foodhub360_postgres_data

# نسخ احتياطي
docker run --rm -v foodhub360_postgres_data:/data -v $(pwd):/backup \
  alpine tar czf /backup/postgres_backup.tar.gz /data
```

---

## 🔒 الأمان في الإنتاج

### 1. تغيير كلمات المرور
```bash
# في ملف .env
POSTGRES_PASSWORD=your_strong_password_here
MONGO_ROOT_PASSWORD=your_strong_password_here
REDIS_PASSWORD=your_strong_password_here
JWT_SECRET=your_very_long_secret_key_here
```

### 2. إزالة تعريض المنافذ
في `docker-compose.prod.yml`، يمكنك إزالة `ports` للخدمات الداخلية:
- PostgreSQL
- MongoDB
- Redis

### 3. استخدام Secrets
للإنتاج، استخدم Docker Secrets أو متغيرات بيئة آمنة.

---

## 📈 Resource Limits

### التطوير:
- **PostgreSQL**: 512M memory, 1 CPU
- **MongoDB**: 512M memory, 1 CPU
- **Redis**: 256M memory, 0.5 CPU
- **Services**: 768M memory, 1 CPU

### الإنتاج:
- **PostgreSQL**: 1G memory, 2 CPUs
- **MongoDB**: 1G memory, 2 CPUs
- **Redis**: 512M memory, 1 CPU
- **Services**: 1G memory, 2 CPUs (مع replicas)

---

## 🔄 الأوامر الشائعة

```bash
# بناء وإعادة بناء
docker-compose build
docker-compose build --no-cache

# تشغيل في الخلفية
docker-compose up -d

# إيقاف
docker-compose down

# إيقاف مع حذف Volumes (⚠️ يحذف البيانات!)
docker-compose down -v

# عرض السجلات
docker-compose logs -f [service_name]

# إعادة تشغيل خدمة
docker-compose restart [service_name]

# تنفيذ أمر في حاوية
docker-compose exec [service_name] [command]

# عرض استخدام الموارد
docker stats
```

---

## 🐛 استكشاف الأخطاء

### المشكلة: الخدمة لا تبدأ
```bash
# فحص السجلات
docker-compose logs [service_name]

# فحص الحالة
docker-compose ps

# فحص Health Check
docker inspect [container_name] | grep -A 10 Health
```

### المشكلة: JAR file not found
- تأكد من بناء المشروع أولاً: `mvn clean package`
- تحقق من وجود JAR في `target/`

### المشكلة: Port already in use
- غيّر المنفذ في `.env` أو `docker-compose.yml`
- أو أوقف الخدمة التي تستخدم المنفذ

---

## 📚 مراجع إضافية

- [Docker Compose Documentation](https://docs.docker.com/compose/)
- [Dockerfile Best Practices](https://docs.docker.com/develop/develop-images/dockerfile_best-practices/)
- [Spring Boot Docker Guide](https://spring.io/guides/gs/spring-boot-docker/)


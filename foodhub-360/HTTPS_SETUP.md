# HTTPS Configuration Guide

## إعداد HTTPS للإنتاج

### 1. إنشاء SSL Certificate

#### Option 1: استخدام Let's Encrypt (مجاني)
```bash
# تثبيت certbot
sudo apt-get update
sudo apt-get install certbot

# الحصول على شهادة SSL
sudo certbot certonly --standalone -d foodhub.com -d www.foodhub.com
```

#### Option 2: استخدام Java KeyStore
```bash
# إنشاء keystore
keytool -genkeypair -alias foodhub360 \
  -keyalg RSA -keysize 2048 \
  -storetype PKCS12 \
  -keystore keystore.p12 \
  -validity 365 \
  -storepass changeit

# نسخ keystore إلى resources
cp keystore.p12 customer-service/src/main/resources/
cp keystore.p12 order-service/src/main/resources/
```

### 2. Environment Variables

في الإنتاج، استخدم environment variables للـ secrets:

```bash
export SSL_KEYSTORE_PASSWORD=your_secure_password
export JWT_SECRET=your_very_long_and_secure_jwt_secret_key
export JASYPT_ENCRYPTOR_PASSWORD=your_encryption_password
export DATABASE_PASSWORD=your_database_password
```

### 3. تشغيل التطبيق مع HTTPS

```bash
# استخدام production profile
java -jar customer-service.jar --spring.profiles.active=prod
java -jar order-service.jar --spring.profiles.active=prod
```

### 4. Docker Compose Configuration

في `docker-compose.yml`، أضف:

```yaml
services:
  customer-service:
    environment:
      - SPRING_PROFILES_ACTIVE=prod
      - SSL_KEYSTORE_PASSWORD=${SSL_KEYSTORE_PASSWORD}
      - JWT_SECRET=${JWT_SECRET}
      - JASYPT_ENCRYPTOR_PASSWORD=${JASYPT_ENCRYPTOR_PASSWORD}
    volumes:
      - ./keystore.p12:/app/keystore.p12
```

### 5. Load Balancer / Reverse Proxy

في الإنتاج، يُنصح باستخدام Nginx أو Apache كـ reverse proxy:

```nginx
server {
    listen 443 ssl http2;
    server_name foodhub.com;

    ssl_certificate /etc/letsencrypt/live/foodhub.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/foodhub.com/privkey.pem;

    location / {
        proxy_pass https://localhost:8081;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

### 6. Security Headers

أضف security headers في SecurityConfig:

```java
http.headers(headers -> headers
    .httpStrictTransportSecurity(hsts -> hsts
        .maxAgeInSeconds(31536000)
        .includeSubdomains(true)
    )
    .contentTypeOptions(ContentTypeOptionsConfig::and)
    .frameOptions(FrameOptionsConfig::deny)
    .xssProtection(xss -> xss.disable())
);
```

### ملاحظات أمان

1. **لا تضع secrets في الكود**: استخدم environment variables دائماً
2. **استخدم strong passwords**: للـ keystore و JWT secret
3. **حدّث الشهادات**: قبل انتهاء صلاحيتها
4. **استخدم TLS 1.2+ فقط**: في الإنتاج
5. **فعل HSTS**: لفرض HTTPS دائماً


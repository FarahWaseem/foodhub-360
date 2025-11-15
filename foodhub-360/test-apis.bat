@echo off
REM سكريبت Windows لاختبار APIs

set BASE_URL_CUSTOMER=http://localhost:8081
set BASE_URL_ORDER=http://localhost:8083

echo 🧪 بدء اختبار APIs...
echo.

REM اختبار Customer Service Health
echo 1️⃣ اختبار Customer Service Health...
curl -s %BASE_URL_CUSTOMER%/actuator/health
echo.
echo.

REM اختبار Order Service Health
echo 2️⃣ اختبار Order Service Health...
curl -s %BASE_URL_ORDER%/actuator/health
echo.
echo.

REM إنشاء عميل
echo 3️⃣ إنشاء عميل جديد...
curl -X POST %BASE_URL_CUSTOMER%/api/customers ^
  -H "Content-Type: application/json" ^
  -d "{\"name\": \"Test Customer\", \"email\": \"test@example.com\", \"phone\": \"+972599123456\", \"password\": \"password123\", \"addresses\": [{\"type\": \"HOME\", \"street\": \"Test Street 123\", \"city\": \"Gaza\"}]}"
echo.
echo.

echo ✅ انتهى الاختبار!
echo.
echo ملاحظة: للحصول على نتائج أفضل، استخدم PowerShell مع jq أو استخدم Postman


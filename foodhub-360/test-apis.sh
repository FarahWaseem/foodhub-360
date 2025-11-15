#!/bin/bash

# سكريبت لاختبار APIs
# Usage: ./test-apis.sh

BASE_URL_CUSTOMER="http://localhost:8081"
BASE_URL_ORDER="http://localhost:8083"

echo "🧪 بدء اختبار APIs..."
echo ""

# اختبار Customer Service Health
echo "1️⃣ اختبار Customer Service Health..."
curl -s "$BASE_URL_CUSTOMER/actuator/health" | jq .
echo ""

# اختبار Order Service Health
echo "2️⃣ اختبار Order Service Health..."
curl -s "$BASE_URL_ORDER/actuator/health" | jq .
echo ""

# إنشاء عميل
echo "3️⃣ إنشاء عميل جديد..."
CUSTOMER_RESPONSE=$(curl -s -X POST "$BASE_URL_CUSTOMER/api/customers" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Customer",
    "email": "test@example.com",
    "phone": "+972599123456",
    "password": "password123",
    "addresses": [{
      "type": "HOME",
      "street": "Test Street 123",
      "city": "Gaza"
    }]
  }')

echo "$CUSTOMER_RESPONSE" | jq .
CUSTOMER_ID=$(echo "$CUSTOMER_RESPONSE" | jq -r '.customerId')
echo "Customer ID: $CUSTOMER_ID"
echo ""

# جلب العميل
echo "4️⃣ جلب العميل..."
curl -s "$BASE_URL_CUSTOMER/api/customers/$CUSTOMER_ID" | jq .
echo ""

# تحديث نقاط الولاء
echo "5️⃣ تحديث نقاط الولاء..."
curl -s -X PUT "$BASE_URL_CUSTOMER/api/customers/$CUSTOMER_ID/loyalty?points=50" | jq .
echo ""

# إنشاء طلب
echo "6️⃣ إنشاء طلب جديد..."
ORDER_RESPONSE=$(curl -s -X POST "$BASE_URL_ORDER/api/orders" \
  -H "Content-Type: application/json" \
  -d "{
    \"customerId\": \"$CUSTOMER_ID\",
    \"restaurantId\": \"rest-001\",
    \"branchId\": \"branch-001\",
    \"items\": [{
      \"itemId\": \"item-001\",
      \"name\": \"Grilled Chicken\",
      \"quantity\": 2,
      \"unitPrice\": 25.00
    }],
    \"deliveryAddress\": {
      \"street\": \"Test Street 123\",
      \"city\": \"Gaza\",
      \"phone\": \"+972599123456\"
    },
    \"paymentMethod\": \"CREDIT_CARD\"
  }")

echo "$ORDER_RESPONSE" | jq .
ORDER_ID=$(echo "$ORDER_RESPONSE" | jq -r '.orderId')
echo "Order ID: $ORDER_ID"
echo ""

# جلب الطلب
echo "7️⃣ جلب الطلب..."
curl -s "$BASE_URL_ORDER/api/orders/$ORDER_ID" | jq .
echo ""

# تحديث حالة الطلب
echo "8️⃣ تحديث حالة الطلب..."
curl -s -X PUT "$BASE_URL_ORDER/api/orders/$ORDER_ID/status?status=CONFIRMED&note=Order confirmed" | jq .
echo ""

# جلب طلبات العميل
echo "9️⃣ جلب طلبات العميل..."
curl -s "$BASE_URL_ORDER/api/orders/customer/$CUSTOMER_ID" | jq .
echo ""

echo "✅ انتهى الاختبار!"


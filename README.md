# Books API

REST API لإدارة الكتب باستخدام Java 17 و Spring Boot.

## الفريق: 1725000953

| الاسم الثلاثي | الرقم الجامعي | GitHub |  |
|---------------|---------------|--------|-------|
| أحمد عايد العلي | 1721140727 | @AhmadAlali1212
| عبادة خاروف | 1725001000 | @obada-kharouf
| راما الخن | 1720069988 | @ramakh671-lang
| أحمد الحجي | 1725000953 | @mdhj-git 
| سليمان صفيف | 1720041443 | @suliman_sfef 

## التشغيل
المتطلبات: Docker Desktop

docker compose up --build
العنوان: http://localhost:8080/api/books

## العمليات
| الطلب | العملية | الردود |
|---|---|---|
| GET /api/books | عرض الكتب | 200 |
| POST /api/books | إضافة كتاب | 201 أو 400 |
| DELETE /api/books/{id} | حذف كتاب | 204 أو 404 |

مثال لجسم طلب الإضافة:

{"title":"Clean Code","author":"Robert Martin","isbn":"123","publishedYear":2008}
## الطبقات
BookController ← BookService ← BookRepository

الربط عبر Interfaces وحقن الاعتمادية في الـ constructor.
التخزين في الذاكرة، فتُمسح البيانات عند إيقاف التطبيق.

## CI
ملف .github/workflows/ci.yml ينفذ mvn -B package عند كل Push.

## صور
![CI](screenshots/ci.png)
![Docker](screenshots/docker.png)
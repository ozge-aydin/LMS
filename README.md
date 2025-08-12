## LMS (Learning Management System)

Bu proje, öğretmenler, öğrenciler, sınıflar ve kursların yönetimini sağlayan bir Öğrenim Yönetim Sistemi'dir. 

---

### 🚀 Özellikler

- JWT tabanlı kimlik doğrulama
- Rol bazlı kullanıcı yetkilendirme
- Öğrenci-kurs eşleştirmesi
- Öğretmen sınıf atamaları
- PostgreSQL ve Liquibase ile veritabanı yönetimi
- Katmanlı Mimari Yapı
- Global hata yönetimi
- Docker ortamında çalıştırılabilirlik ve Swagger UI üzerinden test edilebilirlik.
- Business rule kontrolleri
- Kullanıcı Giriş & Şifre İşlemleri
- Audit loglama sistemi
- Redis


### Kullanılan Teknolojiler
    Java 21
    Spring Boot 3.5.4
    Spring Security + JWT
    Spring Data JPA
    PostgreSQL
    Redis (session / cache yönetimi)
    Docker & Docker Compose
    Maven
    Lombok
    Validation
    Swagger (OpenAPI 3)

### Veritabanı Yapısı
    users
    profile_types
    brands
    organizations
    classrooms
    courses
    course_assignments
    teacher_classroom_assignments
    audit_event

### 🚀 Kurulum
Docker ortamında çalışmaktadır. Swagger UI ile tüm endpoint’ler test edilebilir durumdadır.
docker-compose.yml dosyası ile PostgreSQL + Redis + Spring Boot birlikte
çalışmalı sağlanmıştır. Liquibase ile proje başladığı anda create ve insert sql leri çalışır ve db kullanıma hazır olur.

### Docker komutları
    docker-compose up --build

### Swagger UI erişim linki
http://localhost:8080/swagger-ui/index.html

### Test Kullanıcıları
    Öğrenci: student1@example.com / 12345
    Öğretmen: teacher1@example.com / 12345
    Admin: admin@example.com / 12345

### 👤 Geliştirici
Özge Aydın – ozge.oksuz063@gmail.com

### 👤 Teslim Tarihi
12.08.2025
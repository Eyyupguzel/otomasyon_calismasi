# Test Automation Project

Kapsamlı test otomasyon projesi:
- **UI Tests**: Java + Selenium WebDriver (Page Factory)
- **API Tests**: Java + RestAssured
- **Load Tests**: Python + Locust

## Proje Yapısı

```
test-automation/
├── src/
│   ├── main/java/com/insider/
│   │   ├── config/                   # Konfigürasyon
│   │   │   └── Constants.java        # URL ve timeout sabitleri
│   │   ├── pages/                    # UI - Page Object Model (Page Factory)
│   │   │   ├── BasePage.java
│   │   │   ├── HomePage.java
│   │   │   ├── CareersPage.java
│   │   │   └── JobsPage.java
│   │   ├── utils/                    # Yardımcı sınıflar
│   │   │   ├── SeleniumHelper.java
│   │   │   ├── DriverManager.java
│   │   │   └── ScreenshotHelper.java
│   │   └── api/                      # API sınıfları
│   │       ├── models/Pet.java
│   │       ├── endpoints/PetEndpoints.java
│   │       └── utils/ApiHelper.java
│   ├── main/resources/
│   │   └── logback.xml               # Logging konfigürasyonu
│   └── test/java/com/insider/tests/
│       ├── BaseTest.java
│       ├── InsiderTest.java          # UI testleri
│       └── api/
│           ├── BaseApiTest.java
│           └── PetApiTest.java       # API testleri
├── load-tests/                       # Load testleri
│   └── locust/
│       ├── locustfile.py             # N11 search load test
│       ├── requirements.txt
│       └── README.md
├── screenshots/
├── testng.xml
├── testng-api.xml
├── testng-all.xml
├── pom.xml
└── README.md
```

## Teknolojiler

### UI Testleri
- **Java 17**
- **Selenium WebDriver 4.18.1**
- **TestNG 7.9.0**
- **WebDriverManager 5.7.0**
- **Page Factory Pattern**
- **SLF4J + Logback** (logging)

### API Testleri
- **RestAssured 5.4.0**
- **Jackson 2.16.1** (JSON serialization)

### Load Testleri
- **Python 3**
- **Locust**

## Kurulum

### Gereksinimler
- Java JDK 17 veya üzeri
- Maven 3.6 veya üzeri
- Chrome ve/veya Firefox tarayıcı
- Python 3 (Load testleri için)

### Bağımlılıkları Yükleme
```bash
mvn clean install -DskipTests
```

## Testleri Çalıştırma

### UI Testleri

```bash
# Chrome ile (varsayılan)
mvn test

# Firefox ile
mvn test -Dbrowser=firefox

# Belirli test suite
mvn test -DsuiteXmlFile=testng.xml
mvn test -DsuiteXmlFile=testng-firefox.xml

# Tek bir test çalıştırma
mvn test -Dtest=InsiderTest#testInsiderHomePageIsOpenedAndLoaded
```

### API Testleri

```bash
# API testlerini çalıştır
mvn test -DsuiteXmlFile=testng-api.xml

# veya Maven profili ile
mvn test -Papi
```

### Tüm Testler (UI + API)

```bash
mvn test -DsuiteXmlFile=testng-all.xml
```

## Test Senaryoları

### UI Test Senaryoları (InsiderTest)

| Test | Açıklama |
|------|----------|
| Test 1 | Ana sayfa açılır ve tüm bloklar yüklenir |
| Test 2 | QA Careers sayfası, iş filtreleme |
| Test 3 | İş detayları doğrulama (Position, Department, Location) |
| Test 4 | View Role → Lever yönlendirmesi |
| Test 5 | End-to-End tam akış testi |

### API Test Senaryoları (PetApiTest)

#### Positive Tests
| Test | Endpoint | Açıklama |
|------|----------|----------|
| CREATE | POST /pet | Yeni pet oluşturma |
| CREATE | POST /pet | Tüm alanlarla pet oluşturma |
| READ | GET /pet/{id} | ID ile pet getirme |
| READ | GET /pet/findByStatus | Status ile pet arama (available/pending/sold) |
| UPDATE | PUT /pet | Pet güncelleme |
| UPDATE | PUT /pet | Sadece isim güncelleme |
| DELETE | DELETE /pet/{id} | Pet silme |
| E2E | CRUD | Tam CRUD döngüsü |

#### Negative Tests
| Test | Endpoint | Senaryo |
|------|----------|---------|
| CREATE | POST /pet | Boş body ile oluşturma |
| READ | GET /pet/{id} | Olmayan ID ile arama |
| READ | GET /pet/{id} | Geçersiz ID formatı |
| READ | GET /pet/findByStatus | Geçersiz status |
| UPDATE | PUT /pet | Olmayan pet güncelleme |
| UPDATE | PUT /pet | Geçersiz status ile güncelleme |
| DELETE | DELETE /pet/{id} | Olmayan pet silme |
| DELETE | DELETE /pet/{id} | Silinmiş pet'i tekrar silme |

## Proje Özellikleri

### Page Factory Pattern
```java
// Element tanımlama
@FindBy(id = "wt-cli-accept-all-btn")
private WebElement cookieAcceptButton;

// Kullanım
seleniumHelper.clickWithJS(cookieAcceptButton);
```

### Constants - Merkezi Konfigürasyon
```java
// URL'ler ve timeout'lar tek yerde
Constants.INSIDER_HOME_URL
Constants.QA_CAREERS_URL
Constants.DEFAULT_TIMEOUT
Constants.ELEMENT_TIMEOUT
```

### SeleniumHelper - Yeniden Kullanılabilir Metodlar
```java
// Click, wait, scroll işlemleri
seleniumHelper.click(element);
seleniumHelper.waitForVisibility(locator);
seleniumHelper.scrollToElement(element);
seleniumHelper.clickWithJS(element);
```

### ApiHelper - REST İşlemleri
```java
// GET, POST, PUT, DELETE metodları
apiHelper.get(endpoint);
apiHelper.post(endpoint, body);
apiHelper.put(endpoint, body);
apiHelper.delete(endpoint);
```

### Pet Model - Builder Pattern
```java
Pet pet = Pet.builder()
    .id(123L)
    .name("Buddy")
    .status("available")
    .build();
```

## Screenshot on Failure

UI testleri başarısız olduğunda ekran görüntüleri `screenshots/` klasörüne kaydedilir.

## Logging

Proje SLF4J + Logback kullanır. Log seviyeleri:
- **INFO**: Genel bilgiler
- **DEBUG**: Detaylı debug bilgileri
- **WARN**: Uyarılar
- **ERROR**: Hatalar

Loglar:
- Konsola yazdırılır
- `target/logs/test-automation.log` dosyasına kaydedilir

## Konfigürasyon

### Timeout Değerleri (`Constants.java`)
- DEFAULT_TIMEOUT: 15 saniye (explicit wait)
- ELEMENT_TIMEOUT: 10 saniye (explicit wait)
- PAGE_LOAD_TIMEOUT: 30 saniye
- TEXT_LOAD_TIMEOUT: 10 saniye

> **Not:** Implicit wait kullanılmıyor - sadece explicit (dinamik) beklemeler tercih edildi.

### API Base URL
```
https://petstore.swagger.io/v2
```

## Raporlama

TestNG raporları:
- `target/surefire-reports/` - HTML raporlar
- `target/logs/` - Log dosyaları

## Load Tests (Locust)

### N11.com Search Module Load Test

```bash
# Kurulum
cd load-tests/locust
pip install -r requirements.txt

# Web UI ile çalıştır
locust -f locustfile.py --host=https://www.n11.com
# Tarayıcıda aç: http://localhost:8089

# Headless (1 kullanıcı, 60 saniye)
locust -f locustfile.py --host=https://www.n11.com --users=1 --spawn-rate=1 --headless -t 60s
```

### Load Test Senaryoları

| Tip | Senaryo | Açıklama |
|-----|---------|----------|
| Positive | Valid Search | Geçerli kelime ile arama |
| Positive | Multi-word | Çoklu kelime arama |
| Positive | Special Chars | Özel karakterli arama |
| Positive | Pagination | Sayfalama testi |
| Positive | Sort | Sıralama ile arama |
| Negative | Empty Query | Boş sorgu (negative) |
| Negative | Long Query | 500+ karakter sorgu |
| Negative | No Results | Sonuçsuz arama |
| Negative | SQL Injection | Güvenlik testi |

## Geliştirici Notları

- UI testleri browser gerektirir
- API testleri browser gerektirmez, direkt çalışır
- Load testleri Python + Locust gerektirir
- Her test bağımsızdır
- Internet bağlantısı gereklidir

## Lisans

Bu proje test amaçlı oluşturulmuştur.

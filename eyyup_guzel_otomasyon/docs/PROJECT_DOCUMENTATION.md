# 📚 Test Automation Project - Teknik Dokümantasyon

Bu dokümantasyon, projedeki tüm sınıfları, metodları ve test case'leri detaylı olarak açıklamaktadır.

---

## 📁 Proje Yapısı

```
src/
├── main/java/com/insider/
│   ├── config/
│   │   └── Constants.java
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── HomePage.java
│   │   ├── CareersPage.java
│   │   └── JobsPage.java
│   ├── utils/
│   │   ├── SeleniumHelper.java
│   │   ├── DriverManager.java
│   │   └── ScreenshotHelper.java
│   └── api/
│       ├── models/Pet.java
│       ├── endpoints/PetEndpoints.java
│       └── utils/ApiHelper.java
├── test/java/com/insider/tests/
│   ├── BaseTest.java
│   ├── InsiderTest.java
│   └── api/
│       ├── BaseApiTest.java
│       └── PetApiTest.java
└── main/resources/
    └── logback.xml

load-tests/locust/
├── locustfile.py
├── requirements.txt
└── README.md
```

---

# 🔧 CONFIG KATMANI

## Constants.java
**Paket:** `com.insider.config`  
**Amaç:** Tüm sabit değerlerin merkezi yönetimi

### Sabitler

| Sabit | Değer | Açıklama |
|-------|-------|----------|
| `INSIDER_HOME_URL` | `https://insiderone.com/` | Ana sayfa URL'i |
| `QA_CAREERS_URL` | `https://insiderone.com/careers/quality-assurance/` | QA kariyer sayfası |
| `OPEN_POSITIONS_URL` | `https://insiderone.com/careers/open-positions/` | Açık pozisyonlar sayfası |
| `PETSTORE_API_BASE_URL` | `https://petstore.swagger.io/v2` | API test base URL |
| `DEFAULT_TIMEOUT` | `15` | Varsayılan bekleme süresi (saniye) |
| `ELEMENT_TIMEOUT` | `10` | Element bekleme süresi (saniye) |
| `PAGE_LOAD_TIMEOUT` | `30` | Sayfa yükleme timeout (saniye) |
| `TEXT_LOAD_TIMEOUT` | `10` | Metin yükleme timeout (saniye) |
| `DEFAULT_RETRY_COUNT` | `3` | Varsayılan yeniden deneme sayısı |
| `LOCATION_ISTANBUL` | `Istanbul, Turkey` | Filtre değeri |
| `DEPARTMENT_QA` | `Quality Assurance` | Filtre değeri |

---

# 📄 PAGES KATMANI (Page Object Model)

## BasePage.java
**Paket:** `com.insider.pages`  
**Amaç:** Tüm sayfa sınıflarının parent class'ı. Ortak özellikleri ve metodları içerir.

### Özellikler
| Özellik | Tip | Açıklama |
|---------|-----|----------|
| `driver` | `WebDriver` | Selenium WebDriver instance |
| `seleniumHelper` | `SeleniumHelper` | Yardımcı metodlar sınıfı |
| `logger` | `Logger` | SLF4J logger |

### Metodlar

| Metod | Dönüş Tipi | Açıklama |
|-------|------------|----------|
| `BasePage(WebDriver driver)` | Constructor | Page Factory başlatır, SeleniumHelper oluşturur |
| `isElementDisplayed(WebElement element)` | `boolean` | Element görünür mü kontrol eder (null-safe) |
| `getCurrentUrl()` | `String` | Mevcut sayfa URL'ini döndürür |
| `getPageTitle()` | `String` | Sayfa başlığını döndürür |
| `waitForPageLoad()` | `void` | Sayfa tamamen yüklenene kadar bekler |
| `waitForPageLoad(int timeout)` | `void` | Özel timeout ile sayfa yüklemesi bekler |
| `scrollToTop()` | `void` | Sayfanın en üstüne scroll yapar |
| `scrollToBottom()` | `void` | Sayfanın en altına scroll yapar |
| `navigateTo(String url)` | `void` | Belirtilen URL'e gider |
| `refreshPage()` | `void` | Sayfayı yeniler |
| `acceptCookies()` | `void` | Cookie banner'ı kabul eder (override edilebilir) |

---

## HomePage.java
**Paket:** `com.insider.pages`  
**Extends:** `BasePage`  
**Amaç:** Insider ana sayfası işlemleri

### Page Factory Elementleri
| Element | Locator | Açıklama |
|---------|---------|----------|
| `cookieAcceptButton` | `@FindBy(id = "wt-cli-accept-all-btn")` | Cookie kabul butonu |
| `cookieAcceptButtonAlt` | `@FindBy(css = ".wt-cli-accept-btn...")` | Alternatif cookie butonu |
| `navigationMenu` | `@FindBy(css = "nav, .navbar...")` | Navigasyon menüsü |
| `navbarLogo` | `@FindBy(css = "a.navbar-brand img...")` | Logo elementi |
| `heroSection` | `@FindBy(css = ".hero, .hero-section...")` | Hero bölümü |
| `footerSection` | `@FindBy(css = "footer, .footer")` | Footer bölümü |
| `companyMenu` | `@FindBy(xpath = "//a[contains(text(),'Company')...]")` | Company menüsü |
| `careersLink` | `@FindBy(xpath = "//a[contains(text(),'Careers')...]")` | Careers linki |

### Metodlar

| Metod | Dönüş Tipi | Açıklama |
|-------|------------|----------|
| `openHomePage()` | `HomePage` | Ana sayfayı açar |
| `acceptCookies()` | `void` | Cookie banner'ı kabul eder |
| `isHomePageOpened()` | `boolean` | Ana sayfanın açıldığını doğrular |
| `isNavigationMenuDisplayed()` | `boolean` | Navigasyon menüsü görünür mü |
| `isLogoDisplayed()` | `boolean` | Logo görünür mü |
| `isHeroSectionDisplayed()` | `boolean` | Hero bölümü görünür mü |
| `isFooterDisplayed()` | `boolean` | Footer görünür mü |
| `areMainBlocksLoaded()` | `boolean` | Tüm ana bloklar yüklü mü |
| `hoverOverCompanyMenu()` | `HomePage` | Company menüsü üzerine hover |
| `clickCareersLink()` | `CareersPage` | Careers linkine tıklar |
| `goToCareersPage()` | `CareersPage` | Careers sayfasına gider (hover + click) |

---

## CareersPage.java
**Paket:** `com.insider.pages`  
**Extends:** `BasePage`  
**Amaç:** Kariyer sayfası işlemleri

### Page Factory Elementleri
| Element | Locator | Açıklama |
|---------|---------|----------|
| `seeAllQAJobsButton` | `@FindBy(xpath = "//a[contains(text(),'See all QA jobs')]")` | Tüm QA işlerini gör butonu |
| `seeAllJobsButtonAlt` | `@FindBy(xpath = "//a[contains(text(),'See all Jobs')...]")` | Alternatif buton |
| `jobsLinkByHref` | `@FindBy(css = "a[href*='open-positions']...")` | Href ile jobs linki |
| `careersPageTitle` | `@FindBy(css = "h1, .page-title...")` | Sayfa başlığı |
| `teamsSection` | `@FindBy(css = ".teams...")` | Teams bölümü |
| `locationsSection` | `@FindBy(css = ".locations...")` | Locations bölümü |
| `lifeAtInsiderSection` | `@FindBy(css = "[class*='life']...")` | Life at Insider bölümü |

### Metodlar

| Metod | Dönüş Tipi | Açıklama |
|-------|------------|----------|
| `openQACareersPage()` | `CareersPage` | QA Careers sayfasını direkt açar |
| `isQACareersPageOpened()` | `boolean` | QA Careers sayfası açık mı |
| `clickSeeAllQAJobsButton()` | `JobsPage` | "See all QA jobs" butonuna tıklar |
| `isTeamsSectionDisplayed()` | `boolean` | Teams bölümü görünür mü |
| `isLocationsSectionDisplayed()` | `boolean` | Locations bölümü görünür mü |
| `isLifeAtInsiderSectionDisplayed()` | `boolean` | Life at Insider bölümü görünür mü |
| `areCareerBlocksDisplayed()` | `boolean` | Kariyer blokları görünür mü |

---

## JobsPage.java
**Paket:** `com.insider.pages`  
**Extends:** `BasePage`  
**Amaç:** İş ilanları listesi sayfası işlemleri

### Page Factory Elementleri
| Element | Locator | Açıklama |
|---------|---------|----------|
| `locationFilter` | `@FindBy(id = "filter-by-location")` | Lokasyon filtresi dropdown |
| `departmentFilter` | `@FindBy(id = "filter-by-department")` | Departman filtresi dropdown |
| `jobsListContainer` | `@FindBy(id = "jobs-list")` | İş ilanları container |
| `jobListItems` | `@FindBy(css = ".position-list-item...")` | İş ilanları listesi |

### By Locators (Child element bulma için)
| Locator | Selector | Açıklama |
|---------|----------|----------|
| `jobPositionLocator` | `.position-title, .job-title, h3` | Pozisyon başlığı |
| `jobDepartmentLocator` | `.position-department, .department` | Departman bilgisi |
| `jobLocationLocator` | `.position-location, .location` | Lokasyon bilgisi |
| `viewRoleButtonLocator` | `a.btn, a[href*='lever']` | View Role butonu |

### Metodlar

| Metod | Dönüş Tipi | Açıklama |
|-------|------------|----------|
| `filterByLocation(String location)` | `JobsPage` | Lokasyona göre filtreler |
| `filterByDepartment(String department)` | `JobsPage` | Departmana göre filtreler |
| `selectFromDropdown(WebElement, String)` | `void` | Dropdown'dan seçim yapar (private) |
| `waitForJobsToReload()` | `void` | İlanların yüklenmesini bekler (private) |
| `filterJobsForQAIstanbul()` | `JobsPage` | Istanbul, QA filtreleri uygular |
| `isJobsListDisplayed()` | `boolean` | İlan listesi görünür mü |
| `getAllJobListings()` | `List<WebElement>` | Tüm iş ilanlarını döndürür |
| `getJobsCount()` | `int` | İlan sayısını döndürür |
| `waitForElementText(WebElement, By)` | `String` | Element metnini bekler (private) |
| `doAllJobsContainQAInPosition()` | `boolean` | Tüm pozisyonlar QA içeriyor mu |
| `doAllJobsContainQAInDepartment()` | `boolean` | Tüm departmanlar QA içeriyor mu |
| `doAllJobsContainIstanbulInLocation()` | `boolean` | Tüm lokasyonlar Istanbul içeriyor mu |
| `verifyAllJobDetails()` | `boolean` | Tüm iş detaylarını doğrular |
| `clickViewRoleButton()` | `void` | View Role butonuna tıklar |
| `isLeverApplicationPage()` | `boolean` | Lever sayfasında mı kontrol eder |
| `clickViewRoleAndVerifyLeverRedirect()` | `boolean` | View Role tıkla ve Lever doğrula |

---

# 🛠️ UTILS KATMANI

## SeleniumHelper.java
**Paket:** `com.insider.utils`  
**Amaç:** Yeniden kullanılabilir Selenium metodları

### Özellikler
| Özellik | Tip | Açıklama |
|---------|-----|----------|
| `driver` | `WebDriver` | WebDriver instance |
| `wait` | `WebDriverWait` | Explicit wait instance |
| `actions` | `Actions` | Mouse/keyboard actions |
| `DEFAULT_TIMEOUT` | `int` | 15 saniye |

### Navigation Metodları
| Metod | Açıklama |
|-------|----------|
| `navigateTo(String url)` | URL'e git ve sayfa yüklemesini bekle |
| `refreshPage()` | Sayfayı yenile |
| `navigateBack()` | Tarayıcı geçmişinde geri git |
| `navigateForward()` | Tarayıcı geçmişinde ileri git |
| `getCurrentUrl()` | Mevcut URL'i al |
| `getPageTitle()` | Sayfa başlığını al |

### Wait Metodları
| Metod | Açıklama |
|-------|----------|
| `waitForVisibility(By locator)` | Element görünür olana kadar bekle |
| `waitForVisibility(By locator, int timeout)` | Özel timeout ile bekle |
| `waitForClickable(By locator)` | Element tıklanabilir olana kadar bekle |
| `waitForClickable(By locator, int timeout)` | Özel timeout ile bekle |
| `waitForPresence(By locator)` | Element DOM'da olana kadar bekle |
| `waitForPresence(By locator, int timeout)` | Özel timeout ile bekle |
| `waitForAllElementsVisible(By locator)` | Tüm elementler görünür olana kadar bekle |
| `waitForUrlContains(String urlPart)` | URL belirli metin içerene kadar bekle |
| `waitForPageLoad()` | document.readyState = complete olana kadar bekle |
| `waitForInvisibility(By locator)` | Element kaybolana kadar bekle |
| `waitForTextPresent(By locator, String text)` | Metin görünene kadar bekle |
| `waitForNumberOfWindows(int count)` | Belirli sayıda pencere olana kadar bekle |

### Click Metodları
| Metod | Açıklama |
|-------|----------|
| `click(By locator)` | Elemente tıkla (clickable bekler) |
| `click(WebElement element)` | WebElement'e tıkla |
| `clickWithJS(By locator)` | JavaScript ile tıkla |
| `clickWithJS(WebElement element)` | WebElement'e JS ile tıkla |
| `doubleClick(By locator)` | Çift tıkla |
| `rightClick(By locator)` | Sağ tıkla |

### Input Metodları
| Metod | Açıklama |
|-------|----------|
| `sendKeys(By locator, String text)` | Elemente metin yaz |
| `sendKeys(WebElement element, String text)` | WebElement'e metin yaz |
| `clearAndType(By locator, String text)` | Temizle ve yaz |
| `pressEnter(By locator)` | Enter tuşuna bas |
| `pressTab(By locator)` | Tab tuşuna bas |

### Dropdown Metodları
| Metod | Açıklama |
|-------|----------|
| `selectByVisibleText(By locator, String text)` | Görünen metne göre seç |
| `selectByValue(By locator, String value)` | Value'ya göre seç |
| `selectByIndex(By locator, int index)` | Index'e göre seç |
| `selectOptionContainingText(By locator, String partialText)` | Kısmi metin içeren seçeneği seç |

### Get Metodları
| Metod | Açıklama |
|-------|----------|
| `getText(By locator)` | Element metnini al |
| `getText(WebElement element)` | WebElement metnini al |
| `getAttribute(By locator, String attribute)` | Attribute değerini al |
| `getElements(By locator)` | Tüm eşleşen elementleri al |
| `getElement(By locator)` | Tek element al |

### Verification Metodları
| Metod | Açıklama |
|-------|----------|
| `isDisplayed(By locator)` | Element görünür mü (5s timeout) |
| `isDisplayed(By locator, int timeout)` | Özel timeout ile kontrol |
| `isDisplayedNoWait(By locator)` | Beklemeden kontrol |
| `isEnabled(By locator)` | Element aktif mi |
| `isSelected(By locator)` | Element seçili mi |
| `isElementPresent(By locator)` | Element DOM'da var mı |

### Scroll Metodları
| Metod | Açıklama |
|-------|----------|
| `scrollToElement(By locator)` | Elemente scroll yap |
| `scrollToElement(WebElement element)` | WebElement'e scroll yap |
| `scrollToTop()` | Sayfanın en üstüne scroll |
| `scrollToBottom()` | Sayfanın en altına scroll |
| `scrollByPixels(int x, int y)` | Piksel kadar scroll |

### Hover Metodları
| Metod | Açıklama |
|-------|----------|
| `hoverOver(By locator)` | Element üzerine hover |
| `hoverOver(WebElement element)` | WebElement üzerine hover |

### Frame Metodları
| Metod | Açıklama |
|-------|----------|
| `switchToFrame(By locator)` | Locator ile frame'e geç |
| `switchToFrame(int index)` | Index ile frame'e geç |
| `switchToFrame(String nameOrId)` | Name/ID ile frame'e geç |
| `switchToDefaultContent()` | Ana içeriğe dön |

### Window/Tab Metodları
| Metod | Açıklama |
|-------|----------|
| `getMainWindowHandle()` | Ana pencere handle'ını al |
| `getAllWindowHandles()` | Tüm pencere handle'larını al |
| `switchToWindow(String handle)` | Belirli pencereye geç |
| `switchToNewWindow()` | Yeni açılan pencereye geç |
| `closeCurrentWindowAndSwitchToMain(String handle)` | Pencereyi kapat ve ana pencereye dön |

### Alert Metodları
| Metod | Açıklama |
|-------|----------|
| `acceptAlert()` | Alert'i kabul et |
| `dismissAlert()` | Alert'i reddet |
| `getAlertText()` | Alert metnini al |
| `sendTextToAlert(String text)` | Alert'e metin gönder |

### JavaScript Metodları
| Metod | Açıklama |
|-------|----------|
| `executeJS(String script)` | JavaScript çalıştır |
| `executeJS(String script, Object... args)` | Argümanlarla JS çalıştır |
| `highlightElement(By locator)` | Elementi vurgula (debug için) |

---

## DriverManager.java
**Paket:** `com.insider.utils`  
**Amaç:** WebDriver yönetimi ve konfigürasyonu

### Sabitler
| Sabit | Değer | Açıklama |
|-------|-------|----------|
| `PAGE_LOAD_TIMEOUT` | `30` | Sayfa yükleme timeout (saniye) |

### Metodlar

| Metod | Dönüş Tipi | Açıklama |
|-------|------------|----------|
| `initializeDriver(String browserName)` | `WebDriver` | Tarayıcıya göre driver başlatır |
| `initializeChrome()` | `WebDriver` | Chrome driver başlatır (private) |
| `initializeFirefox()` | `WebDriver` | Firefox driver başlatır (private) |
| `configureDriver(WebDriver driver)` | `void` | Driver ayarlarını yapar (private) |
| `getDriver()` | `WebDriver` | Mevcut driver'ı döndürür |
| `quitDriver()` | `void` | Driver'ı kapatır ve ThreadLocal'dan temizler |

### Chrome Options
- `--start-maximized` - Maximize başlat
- `--disable-notifications` - Bildirimleri kapat
- `--disable-popup-blocking` - Popup engellemeyi kapat
- `--disable-infobars` - Info bar'ları kapat
- `--remote-allow-origins=*` - CORS izin ver

---

## ScreenshotHelper.java
**Paket:** `com.insider.utils`  
**Amaç:** Test başarısız olduğunda ekran görüntüsü alma

### Sabitler
| Sabit | Değer | Açıklama |
|-------|-------|----------|
| `SCREENSHOT_DIR` | `screenshots` | Screenshot klasörü |

### Metodlar

| Metod | Dönüş Tipi | Açıklama |
|-------|------------|----------|
| `takeScreenshot(WebDriver driver, String screenshotName)` | `String` | İsimle screenshot alır |
| `takeScreenshot(WebDriver driver, String testClassName, String testMethodName)` | `String` | Test sınıfı ve metod adıyla screenshot alır |

**Dosya Formatı:** `{screenshotName}_{yyyyMMdd_HHmmss}.png`

---

# 🌐 API KATMANI

## Pet.java
**Paket:** `com.insider.api.models`  
**Amaç:** Petstore API için Pet modeli

### Alanlar
| Alan | Tip | Açıklama |
|------|-----|----------|
| `id` | `Long` | Pet ID |
| `category` | `Category` | Kategori bilgisi |
| `name` | `String` | Pet adı |
| `photoUrls` | `List<String>` | Fotoğraf URL'leri |
| `tags` | `List<Tag>` | Etiketler |
| `status` | `String` | Durum (available/pending/sold) |

### İç Sınıflar
- **Category:** `id`, `name` alanları
- **Tag:** `id`, `name` alanları
- **PetBuilder:** Builder pattern implementasyonu
- **Status (enum):** `AVAILABLE`, `PENDING`, `SOLD`

### Metodlar
| Metod | Açıklama |
|-------|----------|
| `Pet.builder()` | Builder başlatır |
| `builder.id(Long id)` | ID set eder |
| `builder.name(String name)` | İsim set eder |
| `builder.category(Long id, String name)` | Kategori set eder |
| `builder.status(String status)` | Status set eder |
| `builder.build()` | Pet nesnesi oluşturur |

---

## ApiHelper.java
**Paket:** `com.insider.api.utils`  
**Amaç:** REST API çağrıları için yardımcı sınıf

### Metodlar

| Metod | Dönüş Tipi | Açıklama |
|-------|------------|----------|
| `get(String endpoint)` | `Response` | GET isteği |
| `get(String endpoint, String paramName, Object paramValue)` | `Response` | Path param ile GET |
| `getWithQueryParam(String endpoint, String paramName, Object paramValue)` | `Response` | Query param ile GET |
| `post(String endpoint, Object body)` | `Response` | Body ile POST |
| `post(String endpoint)` | `Response` | Body'siz POST |
| `put(String endpoint, Object body)` | `Response` | PUT isteği |
| `delete(String endpoint)` | `Response` | DELETE isteği |
| `delete(String endpoint, String paramName, Object paramValue)` | `Response` | Path param ile DELETE |
| `extractAs(Response response, Class<T> clazz)` | `T` | Response'u class'a çevir |
| `getStatusCode(Response response)` | `int` | Status code al |
| `getResponseBody(Response response)` | `String` | Body'yi string olarak al |
| `getJsonPath(Response response, String jsonPath)` | `T` | JSON path ile değer al |
| `verifyStatusCode(Response response, int expected)` | `boolean` | Status code doğrula |

---

## PetEndpoints.java
**Paket:** `com.insider.api.endpoints`  
**Amaç:** Pet endpoint'leri için metodlar

### Endpoint Paths
| Sabit | Değer |
|-------|-------|
| `PET_ENDPOINT` | `/pet` |
| `PET_BY_ID_ENDPOINT` | `/pet/{petId}` |
| `PET_BY_STATUS_ENDPOINT` | `/pet/findByStatus` |

### Metodlar

| Metod | HTTP | Açıklama |
|-------|------|----------|
| `createPet(Pet pet)` | POST /pet | Yeni pet oluştur |
| `getPetById(Long petId)` | GET /pet/{id} | ID ile pet getir |
| `getPetsByStatus(String status)` | GET /pet/findByStatus | Status ile ara |
| `getPetsByStatus(Pet.Status status)` | GET /pet/findByStatus | Enum ile ara |
| `updatePet(Pet pet)` | PUT /pet | Pet güncelle |
| `deletePet(Long petId)` | DELETE /pet/{id} | Pet sil |
| `extractPet(Response response)` | - | Response'dan Pet çıkar |
| `verifyStatusCode(Response, int)` | - | Status code doğrula |

---

# 🧪 TEST KATMANI

## BaseTest.java
**Paket:** `com.insider.tests`  
**Amaç:** UI testleri için parent class

### Özellikler
| Özellik | Tip | Açıklama |
|---------|-----|----------|
| `driver` | `WebDriver` | WebDriver instance |
| `logger` | `Logger` | SLF4J logger |

### Lifecycle Metodları

| Annotation | Metod | Açıklama |
|------------|-------|----------|
| `@BeforeSuite` | `beforeSuite()` | Suite başında çalışır - log yazar |
| `@BeforeMethod` | `setUp(String browser)` | Her test öncesi - driver başlatır |
| `@AfterMethod` | `tearDown(ITestResult result)` | Her test sonrası - screenshot + driver kapat |
| `@AfterSuite` | `afterSuite()` | Suite sonunda çalışır - log yazar |

---

## InsiderTest.java
**Paket:** `com.insider.tests`  
**Extends:** `BaseTest`  
**Amaç:** Insider web sitesi UI testleri

### Test Cases

#### Test 1: `testInsiderHomePageIsOpenedAndLoaded`
**Priority:** 1  
**Açıklama:** Ana sayfanın açıldığını ve tüm ana blokların yüklendiğini doğrular

**Adımlar:**
1. Ana sayfayı aç
2. Cookie'leri kabul et
3. URL'in "insiderone.com" içerdiğini doğrula
4. Navigation menüsünün görünür olduğunu doğrula
5. Hero bölümünün görünür olduğunu doğrula
6. Footer'ın görünür olduğunu doğrula

---

#### Test 2: `testCareersPageAndJobsFilter`
**Priority:** 2  
**Açıklama:** QA Careers sayfasına git, filtreleri uygula, iş listesini doğrula

**Adımlar:**
1. Ana sayfayı aç
2. QA Careers sayfasına git
3. QA Careers sayfasının açıldığını doğrula
4. "See all QA jobs" butonuna tıkla
5. Location: "Istanbul, Turkey" filtrele
6. Department: "Quality Assurance" filtrele
7. İş listesinin görüntülendiğini doğrula

---

#### Test 3: `testJobDetailsVerification`
**Priority:** 3  
**Açıklama:** Tüm işlerin doğru Position, Department ve Location içerdiğini doğrular

**Adımlar:**
1. İş listesi sayfasına git ve filtrele
2. Tüm pozisyonların "Quality Assurance" veya "QA" içerdiğini doğrula
3. Tüm departmanların "Quality Assurance" içerdiğini doğrula
4. Tüm lokasyonların "Istanbul" içerdiğini doğrula

---

#### Test 4: `testViewRoleRedirectsToLever`
**Priority:** 4  
**Açıklama:** View Role butonunun Lever başvuru sayfasına yönlendirdiğini doğrular

**Adımlar:**
1. İş listesi sayfasına git ve filtrele
2. İlk iş ilanına hover yap
3. "View Role" butonuna tıkla
4. Yeni sekmeye geç
5. URL'in "lever.co" içerdiğini doğrula

---

#### Test 5: `testCompleteE2EFlow`
**Priority:** 5  
**Açıklama:** Tüm senaryoları kapsayan end-to-end test

**Adımlar:**
1. Ana sayfa doğrulama
2. Careers sayfasına git ve filtrele
3. İş detaylarını doğrula
4. View Role ve Lever yönlendirmesini doğrula

---

## BaseApiTest.java
**Paket:** `com.insider.tests.api`  
**Amaç:** API testleri için parent class

### Lifecycle Metodları

| Annotation | Metod | Açıklama |
|------------|-------|----------|
| `@BeforeSuite` | `beforeSuite()` | Suite başında - Base URL loglar |
| `@AfterSuite` | `afterSuite()` | Suite sonunda - tamamlandı loglar |

---

## PetApiTest.java
**Paket:** `com.insider.tests.api`  
**Extends:** `BaseApiTest`  
**Amaç:** Petstore API CRUD testleri

### Test Cases - CREATE (POST)

| Test | Priority | Açıklama | Beklenen |
|------|----------|----------|----------|
| `testCreatePet_Positive` | 1 | Geçerli data ile pet oluştur | 200, ID not null |
| `testCreatePet_AllFields_Positive` | 2 | Tüm alanlarla pet oluştur | 200, tüm alanlar set |
| `testCreatePet_EmptyBody_Negative` | 3 | Boş body ile oluştur (negative) | 200/400/405 |

### Test Cases - READ (GET)

| Test | Priority | Açıklama | Beklenen |
|------|----------|----------|----------|
| `testGetPetById_Positive` | 4 | Geçerli ID ile pet getir | 200, doğru pet |
| `testGetPetById_NotFound_Negative` | 5 | Olmayan ID ile getir | 404 |
| `testGetPetById_InvalidIdFormat_Negative` | 6 | Geçersiz ID formatı (0) | 404/400 |
| `testGetPetsByStatus_Available_Positive` | 7 | Status: available | 200, liste |
| `testGetPetsByStatus_Pending_Positive` | 8 | Status: pending | 200, liste |
| `testGetPetsByStatus_Sold_Positive` | 9 | Status: sold | 200, liste |
| `testGetPetsByStatus_InvalidStatus_Negative` | 10 | Geçersiz status | 200/400 |

### Test Cases - UPDATE (PUT)

| Test | Priority | Açıklama | Beklenen |
|------|----------|----------|----------|
| `testUpdatePet_Positive` | 11 | Mevcut pet güncelle | 200, güncellendi |
| `testUpdatePet_NameOnly_Positive` | 12 | Sadece isim güncelle | 200, isim değişti |
| `testUpdatePet_NotFound_Negative` | 13 | Olmayan pet güncelle | 404/200 |
| `testUpdatePet_InvalidStatus_Negative` | 14 | Geçersiz status ile güncelle | 200/400/405 |

### Test Cases - DELETE

| Test | Priority | Açıklama | Beklenen |
|------|----------|----------|----------|
| `testDeletePet_Positive` | 15 | Mevcut pet sil | 200, sonra 404 |
| `testDeletePet_NotFound_Negative` | 16 | Olmayan pet sil | 404 |
| `testDeletePet_AlreadyDeleted_Negative` | 17 | Silinmiş pet tekrar sil | 404 |

### Test Cases - E2E

| Test | Priority | Açıklama |
|------|----------|----------|
| `testCRUD_EndToEnd` | 18 | CREATE → READ → UPDATE → DELETE → VERIFY tam döngü |

### Helper Metodlar
| Metod | Açıklama |
|-------|----------|
| `generateRandomId()` | 100000-999999 arası random ID üretir |

---

# 🔥 LOAD TEST KATMANI

## locustfile.py
**Konum:** `load-tests/locust/`  
**Amaç:** N11.com arama modülü yük testi

### User Classes

#### N11SearchUser
**Wait Time:** 1-3 saniye

##### Positive Test Senaryoları

| Task | Ağırlık | Açıklama |
|------|---------|----------|
| `test_search_valid_keyword` | 3 | Geçerli keyword ile arama |
| `test_search_multiple_words` | 2 | Çoklu kelime ile arama |
| `test_search_with_special_characters` | 2 | Özel karakterli arama |
| `test_search_with_pagination` | 2 | Sayfalama testi (sayfa 2) |
| `test_search_with_sort` | 1 | Sıralama ile arama |

##### Negative Test Senaryoları

| Task | Ağırlık | Açıklama |
|------|---------|----------|
| `test_search_empty_query` | 1 | Boş sorgu |
| `test_search_very_long_query` | 1 | 500 karakter sorgu |
| `test_search_no_results_keyword` | 1 | Sonuç döndürmeyecek sorgu |
| `test_search_sql_injection_attempt` | 1 | SQL injection denemesi |

##### Supplementary Senaryolar

| Task | Açıklama |
|------|----------|
| `test_search_autocomplete` | Autocomplete API testi |

#### N11SearchLoadTest
**Wait Time:** 0.5-1 saniye  
**Amaç:** Stres testi için hızlı aramalar

#### N11PositiveTestUser
**Amaç:** Sadece pozitif senaryoları çalıştırır

#### N11NegativeTestUser
**Amaç:** Sadece negatif senaryoları çalıştırır

### Kullanım

```bash
# Web UI ile çalıştır
locust -f locustfile.py --host=https://www.n11.com

# 1 kullanıcı, headless
locust -f locustfile.py --host=https://www.n11.com --users=1 --spawn-rate=1 --headless -t 60s
```

---

# 📋 TESTNG XML DOSYALARI

## testng.xml
Chrome tarayıcı ile UI testleri

## testng-firefox.xml
Firefox tarayıcı ile UI testleri

## testng-api.xml
API testleri (browser gerektirmez)

## testng-all.xml
UI + API testleri birlikte

## testng-all-browsers.xml
Chrome ve Firefox ile paralel UI testleri

---

# 🔧 KONFIGÜRASYON DOSYALARI

## pom.xml
Maven bağımlılıkları ve build konfigürasyonu

### Ana Bağımlılıklar
- Selenium WebDriver 4.18.1
- TestNG 7.9.0
- WebDriverManager 5.7.0
- RestAssured 5.4.0
- Jackson 2.16.1
- SLF4J 2.0.12
- Logback 1.5.3

### Maven Profilleri
- `chrome` (default) - Chrome ile test
- `firefox` - Firefox ile test
- `api` - API testleri

## logback.xml
Logging konfigürasyonu

- Console output
- File output: `target/logs/test-automation.log`
- Log pattern: `%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n`

---

# 📊 ÖZET İSTATİSTİKLER

| Kategori | Sayı |
|----------|------|
| **Java Sınıfları** | 14 |
| **Page Object Sınıfları** | 4 |
| **Utility Sınıfları** | 3 |
| **API Sınıfları** | 3 |
| **Test Sınıfları** | 4 |
| **UI Test Case** | 5 |
| **API Test Case** | 18 |
| **Load Test Senaryosu** | 10 |
| **SeleniumHelper Metod** | 50+ |

---

*Bu dokümantasyon otomatik olarak oluşturulmuştur.*  
*Son güncelleme: 2026-02-05*

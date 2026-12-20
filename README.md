# QA13 Final Layihə: UI və API Test Avtomatlaşdırması

Bu layihədə iki ayrı sayt üçün avtomatlaşdırılmış testlər yazılıb:

- **UI testləri**: [irshad.az](https://irshad.az/az) (axtarış, naviqasiya, səbət) və [practicesoftwaretesting.com](https://practicesoftwaretesting.com) (qeydiyyat, login, logout). Irshad.az-da login telefon nömrəsi və SMS ilə işlədiyi üçün hesab testləri Toolshop-da aparılıb.
- **API testləri**: [api.practicesoftwaretesting.com](https://api.practicesoftwaretesting.com/api/documentation) (məhsullar, axtarış, istifadəçi qeydiyyatı, login, silmə).

## Texnologiyalar
- Java 21, Maven
- Selenium WebDriver 4.25.0
- RestAssured 5.5.0 (Jackson ilə JSON serializasiyası)
- TestNG 7.10.2
- Page Object Model

## Layihənin strukturu
```
Irshad_QA_Automation_Project
├── docs
│   └── test-results.png            yaşıl nəticənin ekran görüntüsü
├── src/test/java
│   ├── api
│   │   ├── ApiSpec                 ortaq RequestSpecification (baza URL, JSON başlıqları)
│   │   ├── BaseApiTest             bütün API testlərinin əsas klası
│   │   ├── UserApi                 köməkçi: qeydiyyat, login, silmə, test istifadəçisi yaratma
│   │   ├── ProductApiTest
│   │   ├── UserApiTest
│   │   └── AccountLifecycleApiTest
│   ├── base
│   │   ├── BaseTest                driver-in açılması/bağlanması, uğursuz testdə screenshot
│   │   └── ToolshopBaseTest        BaseTest-dən miras, Toolshop URL-i ilə
│   ├── models
│   │   ├── ProductInfo
│   │   └── UserData
│   ├── pages                       Irshad.az səhifə klasları
│   │   ├── BasePage
│   │   ├── HomePage
│   │   ├── LoginPage
│   │   ├── SearchResultsPage
│   │   ├── BasketPopup
│   │   ├── CartPage
│   │   ├── ComparePage
│   │   ├── WishlistPage
│   │   └── toolshop                Toolshop səhifə klasları
│   │       ├── ToolshopHomePage
│   │       ├── ToolshopLoginPage
│   │       ├── ToolshopAccountPage
│   │       └── ToolshopRegisterPage
│   ├── ui
│   │   ├── HomePageTest
│   │   ├── SearchTest
│   │   ├── NavigationTest
│   │   ├── CartTest
│   │   └── toolshop
│   │       ├── RegisterTest
│   │       └── LoginTest
│   └── utils
│       ├── Urls                    bütün URL-lər bir yerdə
│       ├── TestDataUtil            unikal test datası
│       ├── PriceUtils              qiymətin mətndən rəqəmə çevrilməsi
│       └── ScreenshotUtil          uğursuz testdə ekran görüntüsü
├── pom.xml
├── testng.xml                      tam suite (UI və API ayrı <test> bloklarında)
├── smoke.xml                       yalnız smoke qrupu
├── .gitignore
└── README.md
```

## Necə işlətməli
Tələblər: JDK 21, Google Chrome, internet bağlantısı.

**IntelliJ IDEA-da:** `testng.xml` faylına sağ klik → *Run*.

**Maven ilə** (Maven quraşdırılıbsa və ya IntelliJ-in Maven panelindən):
```
mvn clean test                              # bütün testlər (testng.xml)
mvn clean test -DsuiteXmlFile=smoke.xml     # yalnız smoke testləri
```
Uğursuz UI testlərinin ekran görüntüləri `target/screenshots` qovluğuna yazılır.

## Nəticə
![Test nəticələri](docs/test-results.png)

Son işə salma: 32 test icrası, 0 uğursuz.

## Testlər

### UI testləri (Irshad.az)
| Sinif | Test |
|---|---|
| HomePageTest | Ana səhifə açılır |
| SearchTest | Axtarış nəticələri açar sözü ehtiva edir (SoftAssert) |
| NavigationTest | Şəxsi kabinet giriş səhifəsinə aparır (URL və başlıq); səbət linki `/sebet`-ə yönəlib; boş müqayisə səhifəsi açılır; boş bəyəndiklərim səhifəsi açılır (4 test) |
| CartTest | Məhsul səbətə əlavə olunur (ad, qiymət, say yoxlanır); məhsul səbətdən silinir |

### UI testləri (Toolshop)
| Sinif | Test |
|---|---|
| RegisterTest | Yeni istifadəçi qeydiyyatdan keçir və login olur (hər işə salmada unikal e-poçt) |
| LoginTest | Düzgün login; yanlış login (@DataProvider, 3 məlumat dəsti); logout. Düzgün login və logout testləri üçün istifadəçi API ilə yaradılır |

### API testləri (Toolshop)
| Sinif | Test |
|---|---|
| ProductApiTest | Məhsul siyahısı (GET /products); yanlış metod (PUT → 405); boş body ilə POST → 422; axtarış (@DataProvider, 3 açar söz); nəticəsiz axtarış; qiymətə görə sıralama; səhifələmə; mövcud olmayan məhsul → 404 |
| UserApiTest | Düzgün login və token; naməlum istifadəçi → 401; boş qeydiyyat → 422; tokensiz silmə → 401 |
| AccountLifecycleApiTest | Ssenari (`priority` + `dependsOnMethods`): qeydiyyat → login → admin tərəfindən silmə → silinmiş hesabla login rədd olunur |

Cəmi: 12 UI test metodu, 16 API test metodu, DataProvider səbəbindən 32 test icrası.

## Test dizaynı
- **Page Object Model:** locator-lar səhifə klaslarında `private`-dir, testlərdə `findElement` yoxdur, səhifələr arası keçid metod zənciri ilə qurulur (13 səhifə klası, bunların 12-si POM-un özüdür, `BasePage` ortaq əsasdır).
- **Miras:** `BaseTest` / `ToolshopBaseTest` UI üçün, `BaseApiTest` API üçün, təkrar kod yoxdur.
- **Gözləmələr:** yalnız explicit wait (`WebDriverWait` + `ExpectedConditions`), `Thread.sleep` istifadə olunmur.
- **Locator seçimi:** unikal və sabit olanlar (id, `data-test`, qapsayıcıya bağlı CSS). Məhsula xas ID və slug-lardan qaçılıb, mütləq xpath yoxdur.
- **Test datası:** hər işə salmada unikal e-poçt (`TestDataUtil`), URL-lər `Urls` klasında bir yerdədir. Testlər paylaşılan demo hesaba söykənmir, öz istifadəçisini yaradır.
- **TestNG:** qruplar (`ui`, `api`, `smoke`, `regression`), `SoftAssert`, `@DataProvider`, `priority` və `dependsOnMethods`, assert-lərdə mesaj.
- **Suite-lər:** `testng.xml` UI (Irshad), UI (Toolshop) və API üçün ayrı `<test>` blokları ilə, `smoke.xml` yalnız `smoke` qrupu ilə.
- **Diaqnostika:** uğursuz UI testlərində avtomatik screenshot.

## Müşahidələr
- Irshad.az-da boş səbət ikonuna klik səhifəni dəyişmir, səbət yalnız məhsul olduqda açılır. Müqayisə və bəyəndiklərim səhifələri boş olduqda da açılır.
- Toolshop qeydiyyat formasında ölkə, poçt indeksi və ev nömrəsi daxil ediləndən sonra küçə, şəhər və ştat avtomatik dolur. Test bu doldurulmanı gözləyir.
- Toolshop-un doğum tarixi sahəsi yalnız həqiqi klaviatura yazısını qəbul edir (JavaScript ilə təyin olunan dəyər formada tanınmır).
- Toolshop-un ümumi demo hesabı (`customer@practicesoftwaretesting.com`) paylaşılan olduğu üçün çoxlu yanlış cəhdlərdən sonra kilidlənir (API cavabı 423). Ona görə testlər bu hesaba söykənmir, hər test API ilə öz istifadəçisini yaradır.
- API `token_type` dəyərini `bearer` (kiçik hərflə) qaytarır, Swagger-də isə `Bearer` yazılıb.
- `POST /products` boş body ilə 401 yox, 422 qaytarır (validasiya autentifikasiyadan əvvəl işləyir).
- Toolshop paylaşılan demo mühitdir, ona görə testlərdə yalnız uydurma məlumatlar istifadə olunur.
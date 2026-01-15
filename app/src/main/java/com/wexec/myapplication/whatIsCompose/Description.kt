package com.wexec.myapplication.whatIsCompose

/**
 * =========================
 *  KOTLIN & JETPACK COMPOSE
 *  TEMEL + DETAYLI NOTLAR
 * =========================
 *
 * -------------------------
 * KOTLIN TEMELLERİ
 * -------------------------
 *
 * var : Değeri sonradan değiştirilebilen değişken tanımlar.
 * val : Değeri değiştirilemeyen (immutable) sabit tanımlar.
 *
 * Kotlin'de mümkün olduğunca val kullanılır.
 * Çünkü bu:
 *  - Daha güvenlidir
 *  - Hataları azaltır
 *  - State yönetimini kolaylaştırır
 *
 * -------------------------
 * JETPACK COMPOSE NEDİR?
 * -------------------------
 *
 * Jetpack Compose, Android için modern bir UI (arayüz) toolkit’idir.
 * XML yerine direkt Kotlin kodu ile arayüz yazmamızı sağlar.
 *
 * Compose "Declarative UI" yaklaşımı kullanır.
 *
 * Yani:
 *  - "Nasıl çizileceğini" değil
 *  - "Ne çizileceğini" söylersin
 *
 * State değişirse UI otomatik güncellenir.
 *
 * -------------------------
 * @Composable
 * -------------------------
 *
 * @Composable anotasyonu:
 *  - Bu fonksiyonun UI ürettiğini belirtir.
 *  - View döndürmez, Unit döner.
 *
 * @Composable fonksiyonlar:
 *  - Sadece UI çizer
 *  - İçinde ağır iş yapılmaz
 *
 * -------------------------
 * setContent { }
 * -------------------------
 *
 * setContent bir lambda (anonymous function) alır.
 *
 * Uygulamanın UI giriş noktasıdır.
 * Genellikle MainActivity içinde bulunur.
 *
 * setContent içinde çağrılan her şey Composable olmalıdır.
 *
 * -------------------------
 * FONT KULLANIMI
 * -------------------------
 *
 * FontFamily oluşturmak için Type.kt dosyasında:
 *
 * val myFontFamily = FontFamily(
 *     Font(R.font.font_name)
 * )
 *
 * Daha sonra Text içinde kullanılır.
 *
 * -------------------------
 * METİN STİLLERİ
 * -------------------------
 *
 * buildAnnotatedString:
 *  - Metnin sadece belirli bir kısmına stil vermek için kullanılır.
 *  - Örneğin bir kelimeyi kırmızı yapmak gibi.
 *
 * -------------------------
 * LAYOUT YAPILARI
 * -------------------------
 *
 * Column:
 *  - Elemanları dikey (vertical) dizer.
 *
 * Row:
 *  - Elemanları yatay (horizontal) dizer.
 *
 * Box:
 *  - Elemanları üst üste koyar.
 *
 * -------------------------
 * HİZALAMA
 * -------------------------
 *
 * Alignment:
 *  - Elemanların hizalanmasını belirtir.
 *
 * Arrangement:
 *  - Elemanlar arasındaki boşluğu düzenler.
 *
 * Column içinde:
 *  - verticalArrangement
 *  - horizontalAlignment
 *
 * Row içinde:
 *  - horizontalArrangement
 *  - verticalAlignment
 *
 * -------------------------
 * MODIFIER
 * -------------------------
 *
 * Modifier:
 *  - UI bileşenlerine özellik ekler.
 *  - Zincirlenebilir.
 *
 * Örnek:
 * Modifier
 *   .padding(16.dp)
 *   .fillMaxWidth()
 *   .clickable { }
 *
 * -------------------------
 * SPACER
 * -------------------------
 *
 * Spacer:
 *  - UI elemanları arasında boşluk bırakmak için kullanılır.
 *
 * -------------------------
 * SCAFFOLD
 * -------------------------
 *
 * Scaffold:
 *  - Uygulama için genel bir iskelet sunar.
 *
 * İçinde:
 *  - TopBar
 *  - BottomBar
 *  - FloatingActionButton
 *  - Content
 *
 * bulunabilir.
 *
 * -------------------------
 * RESPONSIVE TASARIM
 * -------------------------
 *
 * Portrait: Dikey ekran
 * Landscape: Yatay ekran
 *
 * dp (density-independent pixel):
 *  - UI bileşenleri için kullanılır.
 *  - Farklı ekranlarda tutarlı görünür.
 *
 * sp (scale-independent pixel):
 *  - Text boyutları için kullanılır.
 *  - Kullanıcının yazı ayarlarına duyarlıdır.
 *
 * -------------------------
 * STATE & RECOMPOSITION
 * -------------------------
 *
 * State:
 *  - UI'yi etkileyen veridir.
 *
 * mutableStateOf:
 *  - State oluşturur.
 *
 * remember:
 *  - Recomposition sırasında değeri korur.
 *
 * Recomposition:
 *  - State değiştiğinde UI’nin tekrar çizilmesidir.
 *  - Sadece gerekli alanlar yeniden çizilir.
 *
 * -------------------------
 * SIDE EFFECTLER
 * -------------------------
 *
 * LaunchedEffect:
 *  - Parametre değiştiğinde çalışır.
 *  - Coroutine içinde çalışır.
 *  - React useEffect’e benzer.
 *
 * SideEffect:
 *  - Her recomposition’da çalışır.
 *
 * DisposableEffect:
 *  - Cleanup gereken işlemler için kullanılır.
 *
 * -------------------------
 * NAVIGATION
 * -------------------------
 *
 * Navigation için:
 *  - rememberNavController() kullanılır.
 *
 * NavHost:
 *  - startDestination alır.
 *
 * composable("screen_name") {
 *    Screen()
 * }
 *
 * Ekran geçişi:
 * navController.navigate("screen_name")
 *
 * Geri dönüş:
 * navController.popBackStack()
 *
 * -------------------------
 * VIEWMODEL
 * -------------------------
 *
 * ViewModel:
 *  - UI ile iş mantığını ayırır.
 *  - State burada tutulur.
 *
 * ViewModel recomposition’dan etkilenmez.
 *
 * -------------------------
 * LAZY LISTELER
 * -------------------------
 *
 * LazyColumn:
 *  - Dikey liste
 *
 * LazyRow:
 *  - Yatay liste
 *
 * items:
 *  - Liste alır
 *
 * itemsIndexed:
 *  - index + item verir
 *
 * item:
 *  - Tek bir eleman ekler
 *
 * -------------------------
 * API NEDİR?
 * -------------------------
 *
 * API (Application Programming Interface):
 *  - Uygulamaların birbiriyle konuşmasını sağlar.
 *
 * Örnek:
 *  - Hava durumu almak
 *  - Kullanıcı listesi çekmek
 *  - Login işlemi
 *
 * Android’de genellikle:
 *  - REST API
 *  - JSON formatı
 *
 * kullanılır.
 *
 * -------------------------
 * API AKIŞI
 * -------------------------
 *
 * 1. UI istek atar
 * 2. ViewModel çağırır
 * 3. Repository API’ye gider
 * 4. API cevap döner
 * 5. UI güncellenir
 *
 * -------------------------
 * MVVM MİMARİSİ
 * -------------------------
 *
 * Model:
 *  - Data class’lar
 *
 * View:
 *  - Composable’lar
 *
 * ViewModel:
 *  - İş mantığı + State
 *
 * -------------------------
 * ÖZET
 * -------------------------
 *
 * - Compose = Modern UI
 * - State değişirse UI değişir
 * - ViewModel state tutar
 * - API dış dünya ile iletişimdir
 * - Lazy yapılar performanslıdır
 *
 */

/**
 * -------------------------
 * by lazy ve lateinit FARKI
 * -------------------------
 *
 * 1️⃣ by lazy
 *  - Değişken sadece ilk kullanımda başlatılır.
 *  - Immutable (val) ile kullanılır.
 *  - Thread-safe versiyonu default olarak güvenlidir.
 *
 * Örnek:
 *
 * val retrofitInstance: Retrofit by lazy {
 *     Retrofit.Builder()
 *         .baseUrl("https://api.example.com/")
 *         .addConverterFactory(GsonConverterFactory.create())
 *         .build()
 * }
 *
 * Açıklama:
 * - Retrofit instance’ı uygulama çalışınca değil, ihtiyaç duyulunca oluşturulur.
 * - Tekrar tekrar yaratılmaz.
 *
 *
 * 2️⃣ lateinit
 *  - Değişken başlatmayı ertelemek için kullanılır.
 *  - Mutable (var) ile kullanılır.
 *  - Kullanılmadan önce mutlaka initialize edilmeli, aksi halde crash olur.
 *
 * Örnek:
 *
 * lateinit var viewModel: MainViewModel
 *
 * Açıklama:
 * - Genellikle Activity veya Fragment’ta ViewModel veya Binding için kullanılır.
 * - Kullanıma hazır olana kadar değeri atlanabilir.
 *
 * 🔹 Özet:
 * - by lazy → val, kullanımda başlar, thread-safe
 * - lateinit → var, değer sonradan atanacak, initialize edilmeli
 *
 *
 * -------------------------
 * RETROFIT INSTANCE (EN BASİT HALİ)
 * -------------------------
 *
 * Retrofit, Android’de API çağrıları için en çok kullanılan kütüphanelerden biridir.
 *
 * 1️⃣ Gradle:
 * implementation 'com.squareup.retrofit2:retrofit:2.9.0'
 * implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
 *
 * 2️⃣ Retrofit Builder
 *
 * object ApiClient {
 *
 *     val retrofit: Retrofit by lazy {
 *         Retrofit.Builder()
 *             .baseUrl("https://api.example.com/") // API base URL
 *             .addConverterFactory(GsonConverterFactory.create()) // JSON -> Object
 *             .build()
 *     }
 *
 *     val apiService: ApiService by lazy {
 *         retrofit.create(ApiService::class.java)
 *     }
 * }
 *
 * 3️⃣ ApiService interface
 *
 * interface ApiService {
 *
 *     @GET("users")
 *     suspend fun getUsers(): List<User>
 *
 *     @POST("login")
 *     suspend fun login(@Body request: LoginRequest): LoginResponse
 * }
 *
 * 4️⃣ Kullanım
 *
 * // Coroutine scope içinde çağır
 * val users = ApiClient.apiService.getUsers()
 *
 * 🔹 Açıklamalar:
 * - by lazy ile Retrofit instance yalnızca ihtiyaç duyulduğunda oluşturulur
 * - ApiService interface’inde her endpoint için fonksiyon tanımlanır
 * - suspend kullanımı ile coroutine içerisinde çağrılır
 *
 */

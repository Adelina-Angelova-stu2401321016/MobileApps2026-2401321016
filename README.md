# Vispr - Spirit Box / Wordbank Андроид приложение

## 1. Идея
Vispr е Android приложение, разработено на Kotlin, използващо сбор от хардуерни сензори (магнитометър/EMF, барометър, сензор за светлина), за да симулира 'говорене с духове'. Приложението позволява на потребителите да проследяват интензитета на електромагнитни полета, да започват и записват WordBank сесии, да редактират бележки към сесиите, и да персонализират UI настройки.

---

## 2. Как работи
- **Мониторинг на EMF сензор в реално време**: Използва `SensorManager` и Kotlin `callbackFlow` за изчисляване на магнитната индукция ($\mu T$) и визуализирането ѝ върху персонализиран индикатор (`EmfIndicatorView`).
- **Комбиниран сензорен алгоритъм**: `CombinedSensRepository` анализира отклоненията от магнитометъра, барометъра и сензора за светлина, нормализира ги, събира ги в един индекс между 0 и 1, който после умножава по броя думи в заредения речник. Така ги картографира към съответстващ индекс в `WordBank.words`.
- **Запис и управление на сесии**: При стартиране на сесия ("Start Session") думите се логват в реално време. При спиране ("End Session"), логнат потребител получава потвърдителен диалог "Save Session?" за записване на сесията и неините думи в Room DB.
- **Преглед и детайли на сесии**: В екрана "Sessions" потребителят може да преглежда запазените си сесии, да ги изтрива (с потвърждение) или да ги отваря с бутона око за преглед на прихванатите думи и добавяне/изчистване на бележки.
- **Персонализация и теми**: Възможност за промяна на темата (Тъмна, Светла, Системна) от екрана "Settings" и избор на аватарен цвят за профила.

---

## 3. Архитектура

### 🛠 Tech Stack & Dependencies
- **Език**: Kotlin
- **Локално съхранение**: Android Room (v2.7.2) с KSP
- **Жизнен цикъл и архитектура**: ViewModel, StateFlow, Activity KTX, Coroutines
- **Автентикация**: Google Sign-In & Google Play Services Auth, Android Credential Manager
- **Потребителски интерфейс**: Material Design 3, ViewBinding, ConstraintLayout, DrawerLayout, NavigationView, RecyclerView
- **Min SDK**: 24
- **Compile/Target SDK**: 37

### 1. Data Layer (Room v4, Seeding & Static Models)
- **Entities (Room SQLite Database v4)**:
    - `User` (`users` таблица: `userId`, `googleId`, `email`, `dtCreated`, `lastLogin`, `isLoggedIn` състояние, `username`, `avatarColor`).
    - `Session` (`sessions` таблица: `sessionId`, `userId` връзка, `dtSaved` времеви отпечатък, `notes`).
    - `SessionItem` (`session_items` таблица: `wordId`, `sessionId` връзка, `dtWord`, `wordText`, `notes`).
    - `SessionWithItems` (Room релация между `Session` и списък от `SessionItem`).
- **In-Memory & Static Models**:
    - `WordBank` (`data.model.WordBank`): Вграден речник за сензорния алгоритъм.
- **DAOs**:
    - `UserDao`: Операции за автентикация, активен профил и състояние на входа.
    - `SessionDao`: CRUD операции за сесии и прихванати думи.
- **Repositories**:
    - `UserRepository`: Управление на потребителския профил и автентикацията.
    - `SessionRepository`: Управление на сесиите и думите в базата данни.
    - `EmfRepository` и `CombinedSensRepository`: Извличане и обработка на сензорните данни.

### 2. Validation Layer
- `Validatable` интерфейс с шаблони и ограничения:
    - `EMAIL_REGEX`: Валидация на имейл адрес.
    - `USERNAME_REGEX`: Валидация на потребителско име (3–20 алфанумерични символа).
    - `MAX_NOTE_LENGTH`: Ограничение от `250` символа за бележки в Room DB.
- `ValidationRule` data клас за състояние на валидацията и UI съобщения за грешка.

### 3. ViewModel Layer
- `MainViewModel` управлява UI състоянието, реактивните сензорни потоци (`emfProgress`), прихващането на думи и лога чрез Coroutines и `StateFlow`.

### 4. UI Layer & Layouts
- **Activities & Adapters**: `MainActivity`, `LoginActivity`, `SessionsActivity`, `SessionDetailsActivity`, `SettingsActivity`, `SessionAdapter`, `SessionItemAdapter`.
- **Адаптивни подредби (Dual-Orientation Layouts)**: За всички екрани са налични портретни и пейзажни (Landscape) XML подредби.

---

## 4. Потребителски поток
1. **Стартиране на приложението**: Приложението се отваря с автоматично приложена запазена тема.
2. **Мониторинг на сесия**: От "Home View" потребителят натиска "Start Session" за логване на думи в реално време.
3. **Запазване на сесия**: При натискане на "End Session" (ако потребителят е влязъл) се отваря диалог "Save Session?", който записва сесията и думите в Room DB.
4. **Странично меню**: От страничното меню (Navigation Drawer) потребителят може да навигира до "Sessions", "Settings" или "Login / Register".
5. **Преглед и редакция на сесии**: В "Sessions" потребителят вижда списък със сесии. При натискане на окото се отваря "Session Details", където може да редактира бележката към сесията или бележките към отделните думи, както и да ги изтрива.
6. **Настройки и Тема**: В "Settings" потребителят може да променя темата (Dark, Light, System), да редактира потребителското си име или да промени цвета на своя аватар.

---

## 5. Стъпки за стартиране
- `APK стъпки`
1. Изтеглете компилираното приложение и го отворете.
- `Project copy стъпки`
1. Клонирайте или отворете проекта в **Android Studio**.
2. Уверете се, че JDK 11 или 17 е конфигуриран в compileOptions.
3. Изпълнете Sync на Gradle проектните файлове (`Sync Project with Gradle Files`).
4. Стартирайте приложението на Android емулатор или физическо устройство с Android SDK 24+ (`minSdk 24`).
5. За сглобяване през терминал изпълнете:
    - `./gradlew assembleDebug` (за Debug APK)
    - `./gradlew testDebugUnitTest` (за стартиране на модулните тестове)

---

## 6. Тестови акаунти
Приложението включва тестов акаунт:
- **Потребителско име**: `Sadie`
- **Имейл**: `test@vispr.com`
- **User ID**: `testUser`
- **Аватарен цвят**: Cyan (`#00FFCC`)
- **Бърз вход**: На екран "Login / Register" има директен бутон **"Sign in as Sadie (Test User)"** за моментален вход с 1 натискане.

--- 

## 7. Apk 
Можете да изтеглите готовото за употреба APK приложение директно от тук:
- [📥 Изтегли Vispr APK](./app/release/app-release.apk?raw=true) 

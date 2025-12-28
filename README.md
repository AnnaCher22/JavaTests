# UI-тесты: Selenium (Web) + Appium (Android) для Wikipedia

Проект содержит:
- Веб-автотесты для сайта Wikipedia (навигация, поиск, проверки элементов).
- Мобильные автотесты для Android-приложения Wikipedia (поиск статьи, проверка заголовка, прокрутка).

## Технологии и версии
- Java 11+
- Maven
- Selenium WebDriver 4
- TestNG
- Appium Java Client
- WebDriverManager

## Структура проекта
```
src/
 └─ test/
    ├─ java/
    │  ├─ pages/
    │  │  ├─ web/...
    │  │  └─ mobile/...
    │  ├─ tests/
    │  │  ├─ web/...
    │  │  └─ mobile/...
    │  └─ utils/...
    └─ resources/
       ├─ config.properties
       ├─ testng-web.xml
       └─ testng-mobile.xml
```

## Требуемое окружение
- JDK 11+
- Maven
- Google Chrome (для веб-тестов) — либо включите headless.
- Android SDK + AVD Manager (эмулятор Android) или реальное устройство
- Appium Server (Desktop или `appium` через npm)
- APK Wikipedia (если предпочитаете установку по пути `mobile.app`, иначе используйте уже установленное приложение)

## Настройка
1. Установите зависимости:
   ```
   mvn -v
   ```
   Убедитесь, что Maven настроен корректно.

2. Настройте `src/test/resources/config.properties`:
   - `web.baseUrl`: `https://www.wikipedia.org`
   - Мобильные параметры:
     - `mobile.platformVersion`: версия Android эмулятора (например, 11)
     - `mobile.deviceName`: имя эмулятора (например, `Android Emulator`)
     - `mobile.udid`: оставьте пустым для эмулятора, либо укажите устройство
     - `mobile.appPackage` и `mobile.appActivity`: `org.wikipedia` и `org.wikipedia.main.MainActivity`
     - `mobile.app`: пусто, если приложение уже установлено; либо путь к APK
     - `mobile.appiumServerUrl`: `http://127.0.0.1:4723/wd/hub`

3. Запустите Appium Server:
   - Appium Desktop: кнопка Start
   - CLI:
     ```
     npm install -g appium
     appium
     ```

4. Запустите Android-эмулятор:
   - Создайте AVD (например, Android 11) и запустите его через Android Studio/AVD Manager.
   - Убедитесь, что устройство видно: `adb devices`.

5. Установка Wikipedia:
   - Вариант A: заранее установите из Play Store на эмулятор.
   - Вариант B: скачайте APK с официального источника и укажите `mobile.app=/path/to/org.wikipedia.apk` в `config.properties`.

## Запуск тестов

### Веб-тесты (Selenium + TestNG)
- Через Maven:
  ```
  mvn -Dtest=none -Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml test
  ```
- Либо запустите `testng-web.xml` из IDE.

Переключение headless:
```
mvn test -Dweb.headless=true -Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml
```

### Мобильные тесты (Appium + TestNG)
- Убедитесь, что Appium Server запущен и эмулятор активен.
- Запуск:
  ```
  mvn -Dtest=none -Dsurefire.suiteXmlFiles=src/test/resources/testng-mobile.xml test
  ```

## Сценарии покрыты

### Веб
1. Загрузка главной страницы и выбор языка EN — переход на `en.wikipedia.org`.
2. Поиск статьи `Selenium (software)` и проверка заголовка.
3. Проверка наличия оглавления на статье `Software testing`.
4. Выбор языка RU — переход на `ru.wikipedia.org`.

### Мобильные (Wikipedia Android)
1. Проверка загрузки главного экрана (наличие поиска).
2. Поиск статьи `Selenium (software)` и проверка заголовка.
3. Прокрутка содержимого статьи.

Дополнительно можно реализовать:
- Смена языка в настройках и проверка поиска на выбранном языке.
- Прокрутка до конкретного элемента и проверка его наличия.

## Примечания по стабильности
- Локаторы в мобильном приложении могут отличаться в разных версиях Wikipedia. При необходимости уточните id через `uiautomatorviewer`/`Appium Inspector`.
- Используйте `WebDriverWait` и явные ожидания в веб-тестах для динамических элементов.
- Для мобильных прокруток предпочтительно использовать жесты W3C Actions или Appium mobile commands (`mobile: scroll`/`mobile: swipe`) по элементам с устойчивыми идентификаторами.
- В CI запускайте веб-тесты в headless-режиме.

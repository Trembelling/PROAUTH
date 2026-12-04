## 🔐 ProAuth — advanced authorization system with Telegram 2FA

**ProAuth** is a modern authorization plugin for Minecraft servers (Paper 1.21) that provides a high level of security for player accounts. The plugin supports **two-factor authentication via Telegram**, a flexible command system, and convenient administration tools.

### 🚀 Key features

* 🔑 Player registration and login (`/register`, `/login`)
* 🔄 Password change and account logout
* 🤖 **2FA via Telegram**
  Login confirmation with a code from Telegram
* 🛡️ Protection against unauthorized access
* 📊 Admin commands for managing accounts and sessions
* 💾 Data storage in a database
* ⚙️ Support for Minecraft **1.21**

### Build and install

1. Install JDK 21. From the repository root, run `./gradlew build` on macOS/Linux (`sh gradlew build` if the checkout marks the script non-executable), or `gradlew.bat build` in Windows Command Prompt.
2. Copy the plugin JAR from `build/libs/` to the Paper server's `plugins/` directory and start the server.
3. Edit `plugins/ProAuth/config.yml` to configure the plugin. Telegram 2FA is off by default. To enable it, set `telegram.2fa-enabled`, `telegram.bot-token` and `telegram.bot-username`. Keep the token and configured file private.

Run the unit tests with the Gradle wrapper's `test` task. The local development server uses Paper 1.21 (`runServer` task).

### 🧑‍💻 Commands

* `/register <password> <repeat>` - account registration
* `/login <password>` - account login
* `/logout` - logout
* `/changepassword <old> <new> <repeat>` - password change
* `/2fa enable|disable|code|status` - two-factor authentication management
* `/proauth` - administrative commands
* `/vanishlogin` - in develop

### 📌 Who is ProAuth suitable for?

* Servers with **offline mode**
* Projects with increased security requirements
* Minecraft servers that use Telegram in their project ecosystem

---

## 🔐 ProAuth — продвинутая система авторизации с Telegram 2FA

**ProAuth** — это современный плагин авторизации для Minecraft серверов (Paper 1.21), обеспечивающий высокий уровень безопасности аккаунтов игроков. Плагин поддерживает **двухфакторную аутентификацию через Telegram**, гибкую систему команд и удобные инструменты администрирования.

### 🚀 Основные возможности

* 🔑 Регистрация и вход игроков (`/register`, `/login`)
* 🔄 Смена пароля и выход из аккаунта
* 🤖 **2FA через Telegram**
  Подтверждение входа кодом из Telegram
* 🛡️ Защита от несанкционированного доступа
* 📊 Админ-команды для управления аккаунтами и сессиями
* 💾 Хранение данных в базе данных
* ⚙️ Поддержка Minecraft **1.21**

### Сборка и установка

1. Установите JDK 21. Выполните в корне проекта `./gradlew build` для macOS/Linux (`sh gradlew build`, если файл не исполняемый) или `gradlew.bat build` в командной строке Windows.
2. Скопируйте JAR из `build/libs/` в папку `plugins/` сервера Paper и запустите сервер.
3. Настройте `plugins/ProAuth/config.yml`. Telegram 2FA выключена по умолчанию. Для включения задайте `telegram.2fa-enabled`, `telegram.bot-token` и `telegram.bot-username`. Не публикуйте токен или заполненный конфиг.

Модульные тесты запускаются задачей Gradle `test`. Для локального запуска Paper 1.21 есть задача `runServer`.

### 🧑‍💻 Команды

* `/register <password> <repeat>` - регистрация аккаунта
* `/login <password>` - вход в аккаунт
* `/logout` - выход
* `/changepassword <old> <new> <repeat>` - смена пароля
* `/2fa enable|disable|code|status` - управление двухфакторной аутентификацией
* `/proauth` - административные команды
* `/vanishlogin` - в разработке

### 📌 Для кого подойдёт ProAuth?

* Серверы с **offline-mode**
* Проекты с повышенными требованиями к безопасности
* Minecraft-сервера, использующие Telegram в экосистеме проекта

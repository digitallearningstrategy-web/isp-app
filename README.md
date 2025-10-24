# ISP Customer App

A beautiful, modern Android application for ISP customers built with Kotlin and Jetpack Compose. Features an Airbnb-inspired minimal design with Material Design 3 components.

## Features

### Home Screen
- **Welcome Header** - Personalized greeting with customer name and verification badge
- **Speed Statistics** - Real-time download and upload speed display
- **Speed Graph** - Visual representation of network speed over time (last 24 hours)
- **Current Package** - Display of active internet package with speed, price, and data limit
- **Quick Actions** - Create support tickets, run speed tests, and view usage

### Billing Screen
- **Billing Summary** - Overview of total paid and pending amounts
- **Next Payment Due** - Highlighted next payment with amount and due date
- **Billing History** - Complete history of all invoices with status indicators (Paid, Pending, Overdue)
- **Quick Payment** - One-tap payment option for pending bills

### Settings Screen
- **Profile Section** - Display customer information with avatar
- **Profile Settings**
  - Account Information
  - Privacy & Security
  - Notification Preferences
- **Router Settings**
  - WiFi Configuration (SSID, Password)
  - Connected Devices
  - Network Settings (IP, MAC Address, Firmware)
- **General Settings**
  - Language Selection
  - Dark Mode Toggle
  - Help & Support
  - About

### Navigation
- **Bottom Navigation Bar** - Clean, modern tabs for Home, Billing, and Settings
- **Top Bar** - Custom app bar with:
  - Sidebar/Menu icon (left)
  - ISP Connect logo (center)
  - Notification icon with badge (right)
- **Side Drawer** - Navigation drawer with quick access to:
  - Dashboard
  - Speed Test
  - My Tickets
  - Usage History
  - Upgrade Plan
  - Contact Support
  - Refer a Friend
  - Rate Us

## Design

### Color Palette (Airbnb-Inspired)
- **Primary**: Rose/Pink (#FF385C) - Airbnb signature color
- **Secondary**: Teal (#00A699)
- **Background**: Pure White (#FFFFFF)
- **Surface**: Light Gray (#F7F7F7)
- **Text Primary**: Dark Gray (#222222)
- **Text Secondary**: Medium Gray (#717171)
- **Success**: Green (#008A05)
- **Warning**: Orange (#FFB400)
- **Error**: Red (#FF385C)

### Typography
- Clean, modern font stack
- Bold headings for hierarchy
- Medium weight for emphasis
- Regular weight for body text

### UI Components
- **Modern Cards** - Rounded corners (16dp), subtle elevation
- **Buttons** - Rounded (12dp), no elevation, clear states
- **Icons** - Material Icons with consistent sizing
- **Spacing** - Generous padding and margins for breathing room

## Technical Stack

### Core
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material Design 3
- **Navigation**: Navigation Compose
- **Architecture**: MVVM (ready for ViewModel integration)

### Dependencies
- AndroidX Core KTX
- Jetpack Compose BOM
- Material3
- Navigation Compose
- Lifecycle ViewModel Compose

### Build Configuration
- **Compile SDK**: 34
- **Min SDK**: 24
- **Target SDK**: 34
- **Kotlin Version**: 1.9.20
- **Gradle Version**: 8.4
- **Android Gradle Plugin**: 8.2.0

## Project Structure

```
app/src/main/java/com/isp/customer/
├── MainActivity.kt
├── data/
│   └── model/
│       └── Models.kt
├── ui/
│   ├── theme/
│   │   ├── Color.kt
│   │   ├── Type.kt
│   │   └── Theme.kt
│   ├── screens/
│   │   ├── HomeScreen.kt
│   │   ├── BillingScreen.kt
│   │   └── SettingsScreen.kt
│   ├── components/
│   │   ├── TopBar.kt
│   │   ├── Drawer.kt
│   │   ├── Cards.kt
│   │   └── Buttons.kt
│   └── navigation/
│       ├── Screen.kt
│       ├── NavGraph.kt
│       └── BottomNavigation.kt
```

## Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17
- Android SDK 34

### Building the Project
1. Clone the repository
2. Open the project in Android Studio
3. Sync Gradle files
4. Run the app on an emulator or physical device

### Running the App
```bash
./gradlew assembleDebug
./gradlew installDebug
```

## Next Steps for Production

### Backend Integration
- Connect to ISP backend API
- Implement authentication (OAuth 2.0 / JWT)
- Add data persistence with Room Database
- Implement proper state management with ViewModel

### Features to Add
- Real-time speed testing
- Push notifications for billing and network alerts
- Interactive speed graph with actual data
- Payment gateway integration
- Ticket tracking system
- Usage analytics and reports
- Multi-language support
- Offline mode support

### Performance Optimization
- Implement pagination for billing history
- Add image caching for profile pictures
- Optimize Compose performance
- Add loading states and error handling

### Testing
- Unit tests for ViewModels
- UI tests with Compose Testing
- Integration tests
- End-to-end tests

## Design Philosophy

This app follows Airbnb's design principles:
- **Minimal**: Clean, uncluttered interfaces
- **Modern**: Latest Material Design 3 guidelines
- **Functional**: Every element serves a purpose
- **Delightful**: Smooth animations and transitions
- **Accessible**: High contrast, readable text, intuitive navigation

## License

Copyright © 2024 ISP Customer App. All rights reserved.

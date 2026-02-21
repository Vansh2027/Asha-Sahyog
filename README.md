# ASHA Sahayak - Android App

A production-ready Android application built with Jetpack Compose and Material 3 for the ASHA (Accredited Social Health Activist) Sahayak program.

## 🎨 Design System

### Color Scheme
- **Primary Blue**: `#4F63B5` - Main brand color
- **Dark Blue**: `#2F3F8F` - Secondary brand color
- **Light Background**: `#F5F6FA` - App background
- **Soft Blue**: `#E8ECFB` - Card highlights and selections
- **White**: `#FFFFFF` - Card backgrounds

### Typography
- Font Family: **Public Sans** (system default used as fallback)
- Material 3 Typography system for consistent text styles

## 📱 Screens

### 1. Splash Screen
- Animated logo with pulse effect
- Loading indicator
- Auto-navigates to Login after 3 seconds
- Government branding footer

### 2. Login Screen
- Username and password fields with validation
- Password visibility toggle
- Forgot password link
- Help Desk and Language options
- NHM logo in header

### 3. Dashboard Screen
- Administrative info card with location details
- Quick access grid (4 main modules)
- Recent activity feed
- Top app bar with menu and logout
- Bottom navigation bar

### 4. Navigation Drawer
- User profile section with avatar
- Menu items: Dashboard, ASHA, VHSC, History
- Logout option
- ASHA Sahayak branding

### 5. ASHA Module Screen
- List of 6 modules:
  - ASHA Database
  - Visit Form
  - HBNC Details (Home Based Newborn Care)
  - HBYC Details (Home Based Young Child Care)
  - Line List
  - Retirement List
- Search and notification icons
- Back navigation

### 6. Profile Screen
- User information card
- Operational statistics grid (4 cards):
  - Facility Name
  - Number of ASHAs
  - Number of Villages
  - Total Population
- Settings options:
  - Language selection
  - Logout

### 7. Attendance Screen
- Current time and date display
- Location indicator with map placeholder
- Remarks text field
- Mark Attendance button
- Recent activity history
- GPS verification notice

### 8. VHSNC Screen (Village Health, Sanitation & Nutrition Committee)
- Hindi language interface
- 5 main options:
  - Meeting Details (बैठक का विवरण)
  - Member List (सदस्यों की सूची)
  - Monthly Action Plan (मासिक कार्य योजना)
  - Expenditure Details (व्यय का विवरण)
  - Documents (महत्वपूर्ण दस्तावेज)
- Next meeting date info card
- Hindi bottom navigation

## 🏗️ Project Structure

```
app/src/main/java/com/vansh/ashasahayak/
├── MainActivity.kt                          # Main entry point with navigation
├── ui/
│   ├── components/
│   │   └── NavigationDrawer.kt             # Reusable navigation drawer
│   ├── screens/
│   │   ├── SplashScreen.kt                 # Splash/Launch screen
│   │   ├── LoginScreen.kt                  # Login and authentication
│   │   ├── DashboardScreen.kt              # Main dashboard
│   │   ├── ASHAModuleScreen.kt             # ASHA modules list
│   │   ├── ProfileScreen.kt                # User profile
│   │   ├── AttendanceScreen.kt             # Attendance marking
│   │   └── VHSNCScreen.kt                  # VHSNC functions
│   └── theme/
│       ├── Color.kt                         # App colors
│       ├── Theme.kt                         # Material 3 theme
│       └── Type.kt                          # Typography
```

## 🚀 Features

### Material 3 Components Used
- ✅ Scaffold with TopAppBar and BottomNavigationBar
- ✅ Card with elevation
- ✅ OutlinedTextField with icons
- ✅ Button with elevation
- ✅ ModalNavigationDrawer
- ✅ NavigationBar with items
- ✅ Surface for backgrounds
- ✅ Icon with Material Icons

### Navigation
- ✅ NavHost with Compose Navigation
- ✅ Route-based navigation between screens
- ✅ Back stack management
- ✅ Drawer integration with navigation

### UI Features
- ✅ No XML layouts (100% Compose)
- ✅ Proper padding and spacing using dp units
- ✅ Column/Row/Box for layouts
- ✅ LazyColumn for scrollable lists
- ✅ LazyVerticalGrid for grid layouts
- ✅ Animated splash screen
- ✅ Form validation ready
- ✅ State management with remember/mutableStateOf

## 🔧 Dependencies

```gradle
// Added in gradle/libs.versions.toml
navigationCompose = "2.7.5"

// Added in app/build.gradle.kts
implementation(libs.androidx.navigation.compose)
```

## 🎯 Implementation Details

### Theme Configuration
- Custom color scheme matching the design requirements
- Light and dark theme support
- Dynamic color disabled for consistent branding

### State Management
- Local state with `remember` and `mutableStateOf`
- Proper state hoisting for reusable components
- Coroutine scope for drawer and navigation

### Responsive Design
- Flexible layouts that adapt to different screen sizes
- Proper use of weight modifiers
- Aspect ratio for cards
- fillMaxWidth/fillMaxSize for responsiveness

## 📝 Notes

### Logo Placeholders
The app currently uses text placeholders for logos. Replace with actual image resources:
1. Add logo images to `res/drawable/`
2. Update Image composables with `painterResource(R.drawable.logo_name)`

### Localization
- VHSNC screen demonstrates Hindi language support
- Extend to other screens as needed
- Use string resources for production

### API Integration
Screens are ready for API integration:
- Login: Add authentication logic
- Dashboard: Fetch real data
- Attendance: Submit to backend
- Profile: Load user data

## 🏃 Running the Project

1. Open in Android Studio
2. Sync Gradle files
3. Run on emulator or device (API 24+)
4. App starts with Splash Screen → Login → Dashboard

## 🎨 Design Highlights

- Clean, professional government app aesthetic
- Consistent use of primary blue color
- Good contrast ratios for accessibility
- Proper elevation hierarchy
- Smooth navigation flows
- Production-ready code structure

## 📱 Minimum Requirements

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Compile SDK**: 36
- **Kotlin**: 2.0.21
- **Compose BOM**: 2024.09.00

---

Built with ❤️ using Jetpack Compose and Material 3

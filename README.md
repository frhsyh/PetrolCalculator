# Smart Petrol Cost Calculator with BUDI MADANI Rebate

A mobile application developed for the Mobile Technology Assignment (20%) to estimate total petrol costs in Malaysia and apply the BUDI MADANI fuel subsidy for eligible users.

## Features

- **Petrol Type Selection**: Choose between RON95, RON97, or Diesel
- **Cost Calculation**: Automatically computes total petrol cost
- **BUDI MADANI Rebate**: Applies RM1.99/liter subsidy for eligible RON95 users
- **Savings Summary**: Displays total saving and final payable amount
- **About Page**: Author info, GitHub link, and copyright notice
- **Navigation Menu**: Home and About navigation

## Calculation Logic

1. **Total Petrol Cost** = Fuel Usage (L) × Price Per Liter (RM)
2. **BUDI Rebate** = Fuel Usage (L) × RM1.99 *(RON95 eligible users only)*
3. **Total Saving** = Total Petrol Cost − BUDI Rebate
4. **Final Payable** = Total Petrol Cost − BUDI Rebate

### Sample Calculation

| Input | Value |
|-------|-------|
| Petrol type | RON95 |
| Price per liter | RM 4.27 |
| Fuel usage | 40 liters |
| BUDI MADANI eligibility | YES |

- Total Petrol Cost = 40 × RM4.27 = **RM170.80**
- BUDI Rebate = 40 × RM1.99 = **RM79.60**
- Total Saving = RM170.80 − RM79.60 = **RM91.20**

## How to Run

1. Clone this repository
2. Open the project in **Android Studio**
3. Sync Gradle files
4. Run on an emulator or physical Android device (API 24+)

## Tech Stack

- **Language**: Java
- **Platform**: Android (minSdk 24, targetSdk 34)
- **UI**: Material Design Components
- **IDE**: Android Studio

## Author

- **Name**: NUR FARAH AISYAH BINTI SHARUDIN
- **Matric No**: 2025178939
- **Course**: CDCS251

## License

© 2025 Smart Petrol Cost Calculator. All rights reserved.

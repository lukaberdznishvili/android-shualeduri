# Advanced Wealth Tracker

Android midterm project — a financial portfolio tracker built with Single Activity + ViewPager2 + TabLayout architecture.

**Student:** Luka Berdznishvili
**Birth date:** 24 September 2004

---

## K Coefficient Formula

```
K = (name letters + surname letters) / birth day
```

For this project:

```
K = (4 + 13) / 24 = 17 / 24 ≈ 0.7083
```

- `Luka` → 4 letters
- `Berdznishvili` → 13 letters
- Birth day → 24

**Final Savings** formula used in `WealthManager.kt`:

```
Final Savings = (Income − Expenses) × K
```

---

## Naming Convention

All resource IDs are prefixed with: `lb_li_`

- `lb` → initials of "Luka Berdznishvili"
- `li` → last two letters of the surname "Berdznishvi**li**"

Examples: `lb_li_et_income`, `lb_li_btn_save`, `lb_li_view_pager`

---

## Dynamic Orientation

The surname **Berdznishvili** starts with consonant **B** → `ViewPager2` is configured in **VERTICAL** orientation (swipe up/down between tabs).

---

## Architecture

- **MainActivity** — hosts `TabLayout` + `ViewPager2`, gradient header.
- **InputFragment** — Material `TextInputLayout` fields (income, expenses) + save button with `setError` validation. Sends data via **Fragment Result API** (`setFragmentResult`).
- **AnalyticsFragment** — receives data via `setFragmentResultListener`, delegates math to `WealthManager`, displays stat cards.
- **ProfileFragment** — profile card with avatar and detail rows.
- **WealthManager.kt** — all math lives here (not in fragments).

All layouts use **ConstraintLayout**. No `ViewModel` — communication is strictly Fragment Result API, as required.

---

## How to run

1. Open the project folder in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or device (API 24+).

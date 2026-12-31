# Architecture Overview

Dropora is built with **Kotlin**, **Jetpack Compose**, and **Material 3**.

## Layers
- **`model/`** — Data classes and enums (`DropItem`, `UserRole`, `ReliefRequest`, `ReliefResource`, `Volunteer`, `MaterialAllocation`).
- **`ui/`** — Jetpack Compose screens organized by feature.
- **`ui/theme/`** — Brand palette and Material 3 color schemes (`Blue`, `White`, `Orange`).
- **`data/`** — `FirebaseRepository` handling Authentication and Cloud Firestore operations.
- **`util/`** — Shared app constants.

## Navigation Flow
```
Splash -> Welcome -> Login <-> Sign In
                      |
         +------------+------------+
         |                         |
   Admin Dashboard        Volunteer Dashboard
         |                         |
   Requests / Resources /     Drops / Requests /
   Volunteers / Allocation /  Safety Guides / Profile
   Maps / Route Planner /
   Route Sheet / Live Track /
   Safety Guides / History
```

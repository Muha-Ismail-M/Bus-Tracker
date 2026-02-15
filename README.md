# Bus Tracker

Bus Tracker is a Java project that explores a simple, app-style experience for viewing bus-related information in one place—focused on **routes, locations, and schedules**. The repository also includes UI assets (icons + screenshots) that suggest a multi-screen layout similar to a mobile or desktop dashboard.

This repo is a solid foundation for a transit-style application UI: a clean navigation concept, visual map context, and schedule visualization.

---

## What this project is for

Bus Tracker is aimed at making bus information easier to understand at a glance:

- **Where the route is / route context** (map-style view)
- **When the bus is expected / schedule patterns** (chart-style view)
- A simple set of “app pages” that separate concerns (home, route, schedule, profile/settings)

---

## Key features (as represented in the repo)

### Route + map-style visualization
The repository contains a map screenshot asset (`MapTua.png`), which indicates the app includes (or is designed to include) a map-based route view for giving geographic context.

### Schedule visualization
Two schedule chart images are included (`ScheduleChart.png` and `ScheduleChartDark.png`), suggesting the app supports a dedicated schedule screen and includes a light/dark visual treatment.

### Multi-page navigation concept
The included icon set strongly implies a navigation system with screens such as:

- Home
- Location
- Route
- Schedule
- Profile
- Settings

This is a professional UI structure because it keeps route browsing, schedule viewing, and user configuration separate and easy to find.

### Profile data placeholder
A `profileInfo.txt` file is included, suggesting the project supports (or is preparing to support) a user/profile area—useful for preferences like saved routes, home stop, notifications, or theme settings.

---

## Screenshots (included in this repo)

You can embed the existing images directly in the README:

- Map view: `MapTua.png`
- Schedule chart (light): `ScheduleChart.png`
- Schedule chart (dark): `ScheduleChartDark.png`

---

## Tech stack

- **Java** (project is organized as a standard VS Code Java workspace)
- UI assets stored as local image files (PNG icons and screenshots)

The repo uses the common Java workspace structure:
- `src/` for source code
- `bin/` for compiled output

---

## Repository structure (mental map)

- `.vscode/` — editor configuration for the Java workspace
- `src/` — application source code
- `bin/` — compiled output (typical in VS Code Java projects)
- `*.png` assets — icons and UI screenshots used by the app
- `profileInfo.txt` — sample/placeholder profile data

---

## Notes & limitations

- This repository currently reads as a **UI-focused** bus tracking/schedule viewer project.
- If you plan to evolve it into a real-time tracker, you’ll typically add:
  - a transit data source (GTFS schedules and/or GTFS-Realtime / vendor APIs)
  - caching and refresh logic
  - robust error handling for missing/late data
  - user preferences (saved routes/stops, default view)

---

## Roadmap ideas (high impact improvements)

- Add a “Saved Stops / Favorites” feature tied to the profile screen
- Add search + filtering (routes by name/number, stops by proximity)
- Add real-time vehicle positions (when a data source is available)
- Add “service alerts” section for delays/closures
- Add export/share (share a route link or schedule snapshot)
- Add accessibility polish (keyboard navigation, contrast-safe colors, scalable text)

---

## License

No license is currently included.

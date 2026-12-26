# Release Notes

## Version 2.0.0 (December 26, 2026)

### Breaking Changes
* Raised `minSdk` from 16 to **21** (Android 5.0+).
* Upgraded OkHttp dependency in `Snooper-Okhttp` from `3.6.0` to **OkHttp `4.12.0`**.
* Dropped EOL `Snooper-Spring` and `Snooper-Spring-No-Op` modules.

### Highlights & Modernization
* Upgraded build toolchain to Gradle `8.11.1`, AGP `8.7.3`, Kotlin `2.0.21`, JDK 17, and `compileSdk` / `targetSdk` 35.
* Migrated all UI components off removed Kotlin Synthetics to **ViewBinding**.
* Added **Android 15+ edge-to-edge `WindowInsets`** support across all Snooper activities.
* Fixed **Scoped Storage** (Android 10+) log sharing by writing temporary logs to app-private `cacheDir` and removing the `WRITE_EXTERNAL_STORAGE` permission completely.
* Explicitly declared `android:exported="false"` on all internal Snooper activities (Android 12+ hardening).
* Replaced deprecated `AsyncTask` with a thread-safe `Executor`, replaced deprecated `LocalBroadcastManager` with an in-process listener registry, and migrated `FragmentStatePagerAdapter` to **ViewPager2** + `FragmentStateAdapter` (also fixing duplicate `AccordionView` headers on re-attach).
* Fixed SQLite concurrency, cursor leaks, and transaction errors in `SnooperRepo` (closes #33).
* Configured modern **Maven Central Portal** publishing and automated GitHub Actions releases.

## Version 1.5.6 (October 4, 2020)
* Upgrading dependencies

## Version 1.5.5 (February 23, 2020)
* Java -> Kotlin migration
* Fixed Manifest merge error because of conflicting FileProvider
* Fixed random crash while scrolling calls list

## Version 1.5.4 (June 6, 2019)
* Fixing #22
* Migrate support library to AndroidX

## Version 1.5.3 (March 16, 2019)
* Fixing #21
* Update gradle and Android dependencies

## Version 1.5.2 (April 14, 2018)
* Moving DB writes to background thread.

## Version 1.5.1 (November 19, 2017)
* Correcting card-view dependency version

## Version 1.5.0 (October 5, 2017)
* Search functionality on http calls list and on particular response/request
* Fixing crash on deleting http records
* Allowing copy and share functionality of headers

## Version 1.4.0 (August 25, 2017)
* Eliminating Realm dependency and using traditional database support from Android
* Using new guava library instead of old google-collection
* No-op versions

## Version 1.3.0 (June 6, 2017)
* Removed Data Binding dependency
* Fixing infinite loader issue
* Showing client side errors
* Using timestamp to name the log file

## Version 1.0.2 (May 9, 2017)
* Ability to share HTTP call data
* Ability to delete old requests
* UI enhancements

## Version 1.0.1 (Apr 21, 2017)
* Support for Square's OkHttp library
* Bug fixes

## Version 1.0.0 (Mar 21, 2017)
* Snooper core module
* Snooper Spring library
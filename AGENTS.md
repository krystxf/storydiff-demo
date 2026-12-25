# storydiff demo

A pnpm + Turborepo workspace with two JavaScript apps, each with its own agent rules, plus a SwiftUI app and a Compose app:

- `apps/web`: Next.js + Storybook. Read [`apps/web/AGENTS.md`](apps/web/AGENTS.md) before changing it.
- `apps/native`: Expo + React Native Storybook. Read [`apps/native/AGENTS.md`](apps/native/AGENTS.md) before changing it.
- `apps/ios`: SwiftUI app with stories, using the `Storydiff` Swift package from krystxf/storydiff. Not part of the pnpm workspace. `StorydiffDemo.xcodeproj` is generated from `project.yml`: after editing `project.yml`, run `xcodegen` in `apps/ios` and commit the result. Adding or removing Swift files needs no regeneration.
- `apps/android`: Jetpack Compose app with stories, using the Storydiff Kotlin libraries from krystxf/storydiff (JitPack). Not part of the pnpm workspace. Build with its Gradle wrapper (`cd apps/android && ./gradlew assembleDebug`). A new `StoryCollection` must be added to `DemoStories` to be captured.

## Commands

Use pnpm (the version pinned in `package.json`), never npm or yarn. Install from the root:

```bash
pnpm install
pnpm --filter <web|native> <script>  # run one app's script
pnpm build | build-storybook | lint | typecheck  # every app, through Turborepo
```

Run `pnpm lint` and `pnpm typecheck` before declaring any task done.

## Visual regression

`.github/workflows/storydiff-web.yml` (krystxf/storydiff, status `storydiff`), `.github/workflows/storydiff-native.yml` (krystxf/storydiff/react-native, status `storydiff-rn`), `.github/workflows/storydiff-ios.yml` (krystxf/storydiff/ios, status `storydiff-ios`) and `.github/workflows/storydiff-android.yml` (krystxf/storydiff/android, status `storydiff-android`) screenshot every story of their app for the PR and its base. Each only runs when the PR touches its app or the workspace setup.

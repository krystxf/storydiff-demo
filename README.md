# storydiff demo

A demo of the [storydiff](https://github.com/krystxf/storydiff) GitHub Actions. They do visual regression for web Storybook, React Native Storybook, SwiftUI and Jetpack Compose: every story is screenshotted for the PR and its base, and the result is posted as a single, updating pull request comment with before/after/diff images.

See [demo PR #21](https://github.com/krystxf/storydiff-demo/pull/21) for a report.

A pnpm + [Turborepo](https://turborepo.com) workspace with two JavaScript apps, plus a SwiftUI app built with Xcode and a Compose app built with Gradle:

| App | Stack | Checked by |
| --- | --- | --- |
| [`apps/web`](apps/web) | Next.js 16, Storybook 10, shadcn/ui | [`krystxf/storydiff`](https://github.com/krystxf/storydiff): Chromium screenshots of the static Storybook build. Status `storydiff`. |
| [`apps/native`](apps/native) | Expo SDK 58, Expo Router, React Native Storybook 11 | [`krystxf/storydiff/react-native`](https://github.com/krystxf/storydiff/tree/main/react-native): screenshots on an iOS simulator and an Android emulator. Status `storydiff-rn`. |
| [`apps/ios`](apps/ios) | SwiftUI, the `Storydiff` Swift package | [`krystxf/storydiff/ios`](https://github.com/krystxf/storydiff/tree/main/ios): screenshots on an iOS simulator. Status `storydiff-ios`. |
| [`apps/android`](apps/android) | Jetpack Compose, the Storydiff Kotlin libraries | [`krystxf/storydiff/android`](https://github.com/krystxf/storydiff/tree/main/android): screenshots on an Android emulator. Status `storydiff-android`. |

## Get started

```bash
pnpm install
pnpm --filter web dev            # Next.js on http://localhost:3000
pnpm --filter web storybook      # Storybook on http://localhost:6006
pnpm --filter native storybook   # Metro in Storybook mode; press i / a for iOS / Android
open apps/ios/StorydiffDemo.xcodeproj   # run the SwiftUI app to browse its stories
(cd apps/android && ./gradlew installDebug)   # install the Compose app; Open stories browses them
```

Across the JavaScript apps (Turborepo):

```bash
pnpm build             # next build; expo export for iOS and Android
pnpm build-storybook   # apps/web/storybook-static and apps/native/dist-storybook
pnpm lint
pnpm typecheck
```

## How it works

On each PR update, each app's Storydiff workflow captures every story in light and dark mode for the PR and for its base commit, and compares their pixels:

- [`storydiff-web.yml`](.github/workflows/storydiff-web.yml) builds the web Storybook twice and screenshots both builds.
- [`storydiff-native.yml`](.github/workflows/storydiff-native.yml) runs the Expo app in Expo Go on an iOS simulator and an Android emulator in parallel. Each platform is compared with its own base.
- [`storydiff-ios.yml`](.github/workflows/storydiff-ios.yml) runs the SwiftUI app's capture test on an iOS simulator, for the PR and for its base.
- [`storydiff-android.yml`](.github/workflows/storydiff-android.yml) runs the Compose app's instrumented capture test on an Android emulator, for the PR and for its base.

Changed stories block the app's status until someone approves them. Added and removed stories are informational. A workflow only takes screenshots when the PR touches its app (or the workspace setup). Otherwise it passes its status straight away.

Images are uploaded as native GitHub attachments and embedded in the report comment. No screenshots are committed, and no snapshot branch or external image hosting is needed. A report artifact keeps the comparison and the attachment URLs, so approval comments update the report without taking screenshots again.

## Setup

1. Create the repository Actions secret `STORYDIFF_ATTACHMENT_TOKEN`. Its value must be a user PAT or OAuth token with push access. GitHub App installation tokens, including the Actions `GITHUB_TOKEN`, can't upload attachments.
2. Keep the workflows on the default branch: GitHub runs approval-comment events from there.
3. To block merging until visual changes are approved, require the `storydiff`, `storydiff-rn`, `storydiff-ios` and `storydiff-android` statuses in branch protection.

## Approving changes

**Web:** open the HTML report that the comment links to, approve or reject the stories there, and post the comment it makes.

**Native apps:** people with write access can comment:

```text
approve changes Components/HintRow
```

That approves every story of a component. To approve a single story:

```text
approve changes Components/HintRow › Default
```

Editing out or deleting a review or an approval revokes it. A native approval covers both platforms and both themes. Fork PR workflows normally lack the secret and the write permissions needed to publish reports.

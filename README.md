# storydiff demo

A demo of the [storydiff](https://github.com/krystxf/storydiff) GitHub Action. It does visual regression for web Storybook, React Native Storybook, SwiftUI and Jetpack Compose: every story is screenshotted for the PR and its base, and one pull request comment links to a report that shows them before and after.

See [demo PR #21](https://github.com/krystxf/storydiff-demo/pull/21) for a report.

A pnpm + [Turborepo](https://turborepo.com) workspace with two JavaScript apps, plus a SwiftUI app built with Xcode and a Compose app built with Gradle:

| App | Stack | Screenshots |
| --- | --- | --- |
| [`apps/web`](apps/web) | Next.js 16, Storybook 10, shadcn/ui | Chromium, of the static Storybook build |
| [`apps/native`](apps/native) | Expo SDK 58, Expo Router, React Native Storybook 11 | An iOS simulator and an Android emulator |
| [`apps/ios`](apps/ios) | SwiftUI, the `Storydiff` Swift package | An iOS simulator |
| [`apps/android`](apps/android) | Jetpack Compose, the Storydiff Kotlin libraries | An Android emulator |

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

[One workflow](.github/workflows/storydiff.yml) checks every app. On each update of a PR, a job per platform captures every story in light and dark mode, for the PR and for its base commit, and compares their pixels. Only the apps that the PR touches are captured (a change of the workspace setup touches both JavaScript apps).

The last job joins the results into one report, one comment and one status, `storydiff`. Changed stories block the status until someone approves them. Added and removed stories are informational.

The report is a single HTML file, an artifact of the run. No screenshots are committed, and no secret, snapshot branch or image hosting is needed.

## Setup

1. Keep the workflow on the default branch: GitHub runs it from there when someone posts a review.
2. To block merging until visual changes are approved, require the `storydiff` status in branch protection.

## Approving changes

Open the report that the comment links to, approve or reject the stories there, and post the comment it makes. Editing out or deleting a review revokes it.

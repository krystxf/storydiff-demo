# storydiff demo

A demo of [storydiff](https://github.com/krystxf/storydiff) and [storydiff-rn](https://github.com/krystxf/storydiff-rn). They do visual regression for Storybook: every story is screenshotted for the PR and its base, and the result is posted as a single, updating pull request comment with before/after/diff images.

See [demo PR #21](https://github.com/krystxf/storydiff-demo/pull/21) for a report.

A pnpm + [Turborepo](https://turborepo.com) workspace with two apps:

| App | Stack | Checked by |
| --- | --- | --- |
| [`apps/web`](apps/web) | Next.js 16, Storybook 10, shadcn/ui | [storydiff](https://github.com/krystxf/storydiff): Chromium screenshots of the static Storybook build. Status `storydiff`. |
| [`apps/native`](apps/native) | Expo SDK 58, Expo Router, React Native Storybook 11 | [storydiff-rn](https://github.com/krystxf/storydiff-rn): screenshots on an iOS simulator and an Android emulator. Status `storydiff-rn`. |

## Get started

```bash
pnpm install
pnpm --filter web dev            # Next.js on http://localhost:3000
pnpm --filter web storybook      # Storybook on http://localhost:6006
pnpm --filter native storybook   # Metro in Storybook mode; press i / a for iOS / Android
```

Across the workspace (Turborepo):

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

Changed stories block the app's status until someone approves them. Added and removed stories are informational. A workflow only takes screenshots when the PR touches its app (or the workspace setup). Otherwise it passes its status straight away.

Images are uploaded as native GitHub attachments and embedded in the report comment. No screenshots are committed, and no snapshot branch or external image hosting is needed. A report artifact keeps the comparison and the attachment URLs, so approval comments update the report without taking screenshots again.

## Setup

1. Create the repository Actions secret `STORYDIFF_ATTACHMENT_TOKEN`. Its value must be a user PAT or OAuth token with push access. GitHub App installation tokens, including the Actions `GITHUB_TOKEN`, can't upload attachments.
2. Keep the workflows on the default branch: GitHub runs approval-comment events from there.
3. To block merging until visual changes are approved, require the `storydiff` and `storydiff-rn` statuses in branch protection.

## Approving changes

Repository owners, members and collaborators can comment:

```text
approve changes UI/Button
```

That approves every story of a component. To approve a single story:

```text
approve changes UI/Button › Default
```

Editing out or deleting an approval revokes it. A native approval covers both platforms and both themes. Fork PR workflows normally lack the secret and the write permissions needed to publish reports.

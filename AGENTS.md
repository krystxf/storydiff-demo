# storydiff demo

A pnpm + Turborepo workspace with two apps, each with its own agent rules:

- `apps/web`: Next.js + Storybook. Read [`apps/web/AGENTS.md`](apps/web/AGENTS.md) before changing it.
- `apps/native`: Expo + React Native Storybook. Read [`apps/native/AGENTS.md`](apps/native/AGENTS.md) before changing it.

## Commands

Use pnpm (the version pinned in `package.json`), never npm or yarn. Install from the root:

```bash
pnpm install
pnpm --filter <web|native> <script>  # run one app's script
pnpm build | build-storybook | lint | typecheck  # every app, through Turborepo
```

Run `pnpm lint` and `pnpm typecheck` before declaring any task done.

## Visual regression

`.github/workflows/storydiff-web.yml` (krystxf/storydiff, status `storydiff`) and `.github/workflows/storydiff-native.yml` (krystxf/storydiff-rn, status `storydiff-rn`) screenshot every story of their app for the PR and its base. Each only runs when the PR touches its app or the workspace setup.

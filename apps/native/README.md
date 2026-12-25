# storydiff demo · native

The React Native app of the [storydiff demo](../../README.md): an [Expo](https://expo.dev) starter (SDK 58, Expo Router) with on-device [Storybook for React Native](https://storybookjs.github.io/react-native/docs/intro/) v11.

The project was created with [`create-expo-app`](https://www.npmjs.com/package/create-expo-app).

## Get started

1. Install dependencies, from the repository root

   ```bash
   pnpm install
   ```

2. Start the app, from `apps/native`

   ```bash
   pnpm expo start
   ```

In the output, you'll find options to open the app in a

- [development build](https://docs.expo.dev/develop/development-builds/introduction/)
- [Android emulator](https://docs.expo.dev/workflow/android-studio-emulator/)
- [iOS simulator](https://docs.expo.dev/workflow/ios-simulator/)
- [Expo Go](https://expo.dev/go), a limited sandbox for trying out app development with Expo

You can start developing by editing the files inside the **src/app** directory. This project uses [file-based routing](https://docs.expo.dev/router/introduction).

## Storybook

Storybook runs inside the app on a device, simulator or Expo Go. Start Metro in Storybook mode:

```bash
pnpm storybook          # then press i / a to open iOS / Android
pnpm storybook:ios      # open the iOS simulator straight away
pnpm storybook:android  # open the Android emulator straight away
```

These scripts set `STORYBOOK_ENABLED=true`. Then `withStorybook` in [`metro.config.js`](./metro.config.js):

- regenerates `.rnstorybook/storybook.requires.ts` from the `stories` glob in `.rnstorybook/main.ts`
- replaces the app entry (`expo-router/entry`) with [`.rnstorybook/index.ts`](./.rnstorybook/index.ts), so the app opens straight into Storybook

Without the variable, the Metro config stays as it is and the app bundle contains no Storybook code. Run `pnpm start` to get the normal app back.

### Writing stories

Put a `*.stories.tsx` file next to its component anywhere under `src/` (for example [`src/components/themed-text.stories.tsx`](./src/components/themed-text.stories.tsx)). Don't put story files in `src/app/`, because Expo Router treats every file there as a route.

| File | Purpose |
| --- | --- |
| `.rnstorybook/main.ts` | Story globs and Storybook features |
| `.rnstorybook/preview.tsx` | Global decorators and parameters. Stories render on the themed app background |
| `.rnstorybook/index.ts` | Storybook entry point. Wrap the UI with app providers here |
| `.rnstorybook/storybook.requires.ts` | Generated, do not edit. Rebuild it with `pnpm storybook:generate` |

## Visual regression

Pull requests that touch this app get screenshots of every story on an **iOS simulator** and an **Android emulator**, in light and dark mode, from [krystxf/storydiff/react-native](https://github.com/krystxf/storydiff/tree/main/react-native). Each platform is compared with its own screenshots of the PR's base commit, in one updating PR comment with before/after/diff images. Changed stories block the `storydiff-rn` status until someone approves them. See the [workflow](../../.github/workflows/storydiff-native.yml) and the [repository README](../../README.md#approving-changes).

## Get a fresh project

When you're ready, run:

```bash
pnpm reset-project
```

This command will move the starter code to the **example** directory and create a blank **src/app** directory where you can start developing.

### Other setup steps

- If you'd like to set up unit testing, follow our guide on ["Unit Testing with Jest"](https://docs.expo.dev/develop/unit-testing/)
- Learn more about the TypeScript setup in this template in our guide on ["Using TypeScript"](https://docs.expo.dev/guides/typescript/)

## Learn more

To learn more about developing your project with Expo, look at the following resources:

- [Expo documentation](https://docs.expo.dev/): Learn fundamentals, or go into advanced topics with our [guides](https://docs.expo.dev/guides).
- [Learn Expo tutorial](https://docs.expo.dev/tutorial/introduction/): Follow a step-by-step tutorial where you'll create a project that runs on Android, iOS, and the web.

## Join the community

Join our community of developers creating universal apps.

- [Expo on GitHub](https://github.com/expo/expo): View our open source platform and contribute.
- [Discord community](https://chat.expo.dev): Chat with Expo users and ask questions.

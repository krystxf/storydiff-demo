# storydiff-react-native-example

An [Expo](https://expo.dev) starter (SDK 58, Expo Router) with on-device [Storybook for React Native](https://storybookjs.github.io/react-native/docs/intro/) v11.

The project was created with [`create-expo-app`](https://www.npmjs.com/package/create-expo-app).

## Get started

1. Install dependencies

   ```bash
   npm install
   ```

2. Start the app

   ```bash
   npx expo start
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
npm run storybook          # then press i / a to open iOS / Android
npm run storybook:ios      # open the iOS simulator straight away
npm run storybook:android  # open the Android emulator straight away
```

These scripts set `STORYBOOK_ENABLED=true`. Then `withStorybook` in [`metro.config.js`](./metro.config.js):

- regenerates `.rnstorybook/storybook.requires.ts` from the `stories` glob in `.rnstorybook/main.ts`
- replaces the app entry (`expo-router/entry`) with [`.rnstorybook/index.ts`](./.rnstorybook/index.ts), so the app opens straight into Storybook

Without the variable, the Metro config stays as it is and the app bundle contains no Storybook code. Run `npm start` to get the normal app back.

### Writing stories

Put a `*.stories.tsx` file next to its component anywhere under `src/` (for example [`src/components/themed-text.stories.tsx`](./src/components/themed-text.stories.tsx)). Don't put story files in `src/app/`, because Expo Router treats every file there as a route.

| File | Purpose |
| --- | --- |
| `.rnstorybook/main.ts` | Story globs and Storybook features |
| `.rnstorybook/preview.tsx` | Global decorators and parameters. Stories render on the themed app background |
| `.rnstorybook/index.ts` | Storybook entry point. Wrap the UI with app providers here |
| `.rnstorybook/storybook.requires.ts` | Generated, do not edit. Rebuild it with `npm run storybook:generate` |

## Visual regression

Every pull request gets screenshots of every story on an **iOS simulator** and an **Android emulator**, in light and dark mode. Each platform is compared with the same platform's screenshots of the PR's base commit. The results are posted as a single, updating PR comment with before/after/diff images. This is a React Native port of [storydiff](https://github.com/krystxf/storydiff). It lives in this repo as a local action: [`.github/actions/storydiff-react-native`](./.github/actions/storydiff-react-native).

How a run works ([workflow](./.github/workflows/visual-regression.yml)):

1. **capture (ios)** on `macos-15-intel` and **capture (android)** on `ubuntu-latest` run in parallel. Each job boots its device, starts Metro with Storybook enabled and its on-device UI hidden, then opens the app in Expo Go. It selects each story through the Storybook channel server and takes a screenshot once the screen is stable. It does this for the PR, then checks out the base commit and repeats on the same device.
2. **report** diffs each platform against its own base and uploads the images as PR attachments. It then updates the comment and sets the `visual-regression` commit status. Changed stories block that status until someone approves them. Added and removed stories are informational.

### Setup

1. Create the repository Actions secret `VRT_ATTACHMENT_TOKEN`. It must be a user PAT or OAuth token with push access, because the Actions `GITHUB_TOKEN` cannot upload attachments.
2. Keep the workflow on the default branch, because GitHub runs approval-comment events from there.
3. Optionally, require the `visual-regression` status in branch protection.

### Approving changes

Repository owners, members and collaborators can comment:

```text
approve changes Components/HintRow
```

That approves every story of a component. To approve a single story, use:

```text
approve changes Components/HintRow › Default
```

An approval covers both platforms and both themes. Deleting the comment, or editing the approval out of it, revokes the approval.

## Get a fresh project

When you're ready, run:

```bash
npm run reset-project
```

This command will move the starter code to the **example** directory and create a blank **src/app** directory where you can start developing.

### Other setup steps

- To set up ESLint for linting, run `npx expo lint`, or follow our guide on ["Using ESLint and Prettier"](https://docs.expo.dev/guides/using-eslint/)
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

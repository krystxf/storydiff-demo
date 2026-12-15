// Keep this import first: it sets up polyfills that must run before any other Storybook package loads.
import { view } from './storybook.requires';

import AsyncStorage from '@react-native-async-storage/async-storage';
import { registerRootComponent } from 'expo';

/**
 * Storybook entry point.
 *
 * When Metro runs with STORYBOOK_ENABLED=true, `withStorybook` (see metro.config.js)
 * swaps the app entry (`expo-router/entry`) for this file, so the whole app boots
 * into Storybook instead of the router. Wrap `StorybookUIRoot` here with any
 * app-level providers (theme, i18n, state, ...) your stories need.
 */
const StorybookUIRoot = view.getStorybookUI({
  shouldPersistSelection: true,
  storage: {
    getItem: AsyncStorage.getItem,
    setItem: AsyncStorage.setItem,
  },
});

registerRootComponent(StorybookUIRoot);

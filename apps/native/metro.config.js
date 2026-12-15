// Learn more https://docs.expo.io/guides/customizing-metro
const { getDefaultConfig } = require('expo/metro-config');
const { withStorybook } = require('@storybook/react-native/withStorybook');

/** @type {import('expo/metro-config').MetroConfig} */
const config = getDefaultConfig(__dirname);

// Storybook stays out of the bundle unless Metro runs with STORYBOOK_ENABLED=true.
// When enabled, it regenerates .rnstorybook/storybook.requires.ts and swaps the
// app entry (expo-router/entry) for .rnstorybook/index.ts.
module.exports = withStorybook(config);

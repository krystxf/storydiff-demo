import type { Preview } from '@storybook/react-native';
import { StatusBar } from 'expo-status-bar';
import { StyleSheet } from 'react-native';

import { ThemedView } from '@/components/themed-view';
import { Spacing } from '@/constants/theme';

const preview: Preview = {
  decorators: [
    // Render every story on the app's themed background so light/dark mode match the app.
    (Story) => (
      <ThemedView style={styles.container}>
        <StatusBar style="dark" />
        <Story />
      </ThemedView>
    ),
  ],
  parameters: {
    controls: {
      matchers: {
        color: /(background|color)$/i,
        date: /Date$/,
      },
    },
  },
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: Spacing.four,
  },
});

export default preview;

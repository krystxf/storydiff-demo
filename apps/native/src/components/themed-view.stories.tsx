import type { Meta, StoryObj } from '@storybook/react-native';
import { StyleSheet } from 'react-native';

import { ThemedText } from './themed-text';
import { ThemedView } from './themed-view';

import { Spacing } from '@/constants/theme';

const meta = {
  title: 'Components/ThemedView',
  component: ThemedView,
  argTypes: {
    type: {
      control: 'select',
      options: ['background', 'backgroundElement', 'backgroundSelected'],
    },
  },
  render: ({ style, ...args }) => (
    <ThemedView {...args} style={[styles.box, style]}>
      <ThemedText>{args.type ?? 'background'}</ThemedText>
    </ThemedView>
  ),
} satisfies Meta<typeof ThemedView>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Background: Story = {};

export const BackgroundElement: Story = {
  args: { type: 'backgroundElement' },
};

export const BackgroundSelected: Story = {
  args: { type: 'backgroundSelected' },
};

const styles = StyleSheet.create({
  box: {
    padding: Spacing.four,
    borderRadius: Spacing.three,
  },
});

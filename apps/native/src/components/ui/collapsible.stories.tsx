import type { Meta, StoryObj } from '@storybook/react-native';

import { Collapsible } from './collapsible';

import { ThemedText } from '@/components/themed-text';

const meta = {
  title: 'Components/UI/Collapsible',
  component: Collapsible,
  args: {
    title: 'Tap to expand',
    children: (
      <ThemedText type="small">
        This content is hidden until the heading is pressed.
      </ThemedText>
    ),
  },
} satisfies Meta<typeof Collapsible>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {};

export const LongTitle: Story = {
  args: {
    title: 'A much longer heading that shows how the title wraps next to the chevron',
  },
};

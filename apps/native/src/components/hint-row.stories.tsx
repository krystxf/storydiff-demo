import type { Meta, StoryObj } from '@storybook/react-native';

import { HintRow } from './hint-row';

const meta = {
  title: 'Components/HintRow',
  component: HintRow,
} satisfies Meta<typeof HintRow>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {};

export const CustomContent: Story = {
  args: {
    title: 'Open Storybook',
    hint: 'npm run storybook',
  },
};

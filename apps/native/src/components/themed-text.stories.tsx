import type { Meta, StoryObj } from '@storybook/react-native';

import { ThemedText } from './themed-text';

const meta = {
  title: 'Components/ThemedText',
  component: ThemedText,
  args: {
    children: 'The quick brown fox jumps over the lazy dog',
  },
  argTypes: {
    type: {
      control: 'select',
      options: ['default', 'title', 'subtitle', 'small', 'smallBold', 'link', 'linkPrimary', 'code'],
    },
    themeColor: {
      control: 'select',
      options: ['text', 'textSecondary'],
    },
  },
} satisfies Meta<typeof ThemedText>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {};

export const Title: Story = {
  args: { type: 'title', children: 'Title' },
};

export const Subtitle: Story = {
  args: { type: 'subtitle', children: 'Subtitle' },
};

export const Small: Story = {
  args: { type: 'small' },
};

export const SmallBold: Story = {
  args: { type: 'smallBold' },
};

export const Link: Story = {
  args: { type: 'link', children: 'Link' },
};

export const LinkPrimary: Story = {
  args: { type: 'linkPrimary', children: 'Primary link' },
};

export const Code: Story = {
  args: { type: 'code', children: 'npx expo start' },
};

export const Secondary: Story = {
  args: { themeColor: 'textSecondary' },
};

export const Paragraph: Story = {
  args: {
    children:
      'Visual regression tests catch unintended UI changes by comparing screenshots of every story before and after a change, on iOS and Android.',
  },
};

import type { Meta, StoryObj } from '@storybook/react-native';
import { ScrollView } from 'react-native';

import { HintRow } from './hint-row';

const ROWS = Array.from({ length: 60 }, (_, index) => `Row ${index + 1}`);

const meta = {
  title: 'Components/Scrolling',
  component: ScrollView,
} satisfies Meta<typeof ScrollView>;

export default meta;

type Story = StoryObj<typeof meta>;

export const Default: Story = {
  render: () => (
    <ScrollView>
      {ROWS.map((row) => (
        <HintRow key={row} title={row} />
      ))}
    </ScrollView>
  ),
};

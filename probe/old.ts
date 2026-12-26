// Copied into packages/cli/src: pins the screen as the React Native action does, which takes any Android.
import { execSync } from 'node:child_process';

import * as Effect from 'effect/Effect';

import { pinScreen } from '../../native-core/scripts/android.ts';
import { output, runMain } from './runtime.ts';

const started = Date.now();
runMain(
  Effect.gen(function* () {
    yield* pinScreen((command: string) => Effect.map(output('adb', ['shell', command]), (said) => said.trim()), console.log);
    console.log(`PINNED after ${Date.now() - started} ms, allowed=${String(execSync('adb shell settings get global sysui_demo_allowed')).trim()}`);
    yield* Effect.sleep('10 seconds');
    execSync('mkdir -p "$GITHUB_WORKSPACE/out"; adb exec-out screencap -p > "$GITHUB_WORKSPACE/out/after-10.png"', { shell: '/bin/bash' });
  }),
);

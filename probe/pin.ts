// Copied into packages/cli/src of a storydiff checkout: prepares the emulator and pins its screen as a capture does.
import { execSync } from 'node:child_process';

import * as Effect from 'effect/Effect';

import { prepareEmulator } from './native/emulator.ts';
import { runMain } from './runtime.ts';

runMain(
  Effect.scoped(
    Effect.gen(function* () {
      const started = Date.now();
      const ready = yield* prepareEmulator('Pixel_7', undefined, console.log);
      console.log(`prepared after ${Date.now() - started} ms`);
      yield* ready.pin;
      console.log(`PINNED after ${Date.now() - started} ms, allowed=${String(execSync('adb shell settings get global sysui_demo_allowed')).trim()} tries=${String(execSync('adb shell settings get global probe_tries')).trim()}`);
      execSync('mkdir -p "$GITHUB_WORKSPACE/out"');
      for (const seconds of [0, 5, 10, 20]) {
        yield* Effect.sleep(`${seconds === 0 ? 0 : seconds === 20 ? 10 : 5} seconds`);
        execSync(`adb exec-out screencap -p > "$GITHUB_WORKSPACE/out/after-${seconds}.png"`, { shell: '/bin/bash' });
      }
    }),
  ),
);

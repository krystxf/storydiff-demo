// Copied into packages/cli/src of a storydiff checkout: pins the screen as a capture does, and changes the real signal between screenshots.
import { execSync } from 'node:child_process';

import * as Effect from 'effect/Effect';

import { prepareEmulator } from './native/emulator.ts';
import { runMain } from './runtime.ts';

const run = (command: string) => Effect.sync(() => String(execSync(command, { shell: '/bin/bash' })).trim());
const look = (name: string) => run(`mkdir -p "$GITHUB_WORKSPACE/out" && adb exec-out screencap -p > "$GITHUB_WORKSPACE/out/${name}.png"`);
const started = Date.now();
const say = (text: string) => console.log(`${text} after ${Date.now() - started} ms`);

runMain(
  Effect.scoped(
    Effect.gen(function* () {
      const ready = yield* prepareEmulator('Pixel_7', undefined, console.log);
      for (const start of [1, 2, 3]) {
        if (start > 1) {
          const before = yield* run('adb shell pidof com.android.systemui');
          yield* run(`adb shell su 0 kill ${before}`);
          yield* run(`adb shell 'until p=$(pidof com.android.systemui) && [ "$p" != ${before} ]; do sleep 0.2; done'`);
        }
        yield* run('adb emu gsm signal-profile 4');
        yield* ready.pin;
        say(`PINNED start=${start} allowed=${yield* run('adb shell settings get global sysui_demo_allowed')}`);
        yield* Effect.sleep('6 seconds');
        yield* look(`start-${start}-1-signal-4`);
        yield* run('adb emu gsm signal-profile 1');
        yield* Effect.sleep('4 seconds');
        yield* look(`start-${start}-2-signal-1`);
        yield* run('adb emu gsm signal-profile 0');
        yield* Effect.sleep('10 seconds');
        yield* look(`start-${start}-3-signal-0-after-20-s`);
      }
      say('RESULT done');
    }),
  ),
);

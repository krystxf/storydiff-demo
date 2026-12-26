// Copied into packages/cli/src of a storydiff checkout: hides the gesture bar as a capture does, and looks at what a killed run leaves.
import { execSync } from 'node:child_process';

import * as Effect from 'effect/Effect';

import { pinScreen } from '../../native-core/scripts/android.ts';
import { prepareEmulator } from './native/emulator.ts';
import { output, runMain } from './runtime.ts';

const run = (command: string) => Effect.sync(() => String(execSync(command, { shell: '/bin/bash' })).trim());
const adb = (command: string) => run(`adb shell '${command}'`);
const shell = (command: string) => output('adb', ['shell', command]);
const look = (name: string) => run(`mkdir -p "$GITHUB_WORKSPACE/out" && adb exec-out screencap -p > "$GITHUB_WORKSPACE/out/${name}.png"`);
const pause = (seconds: number) => Effect.sleep(`${seconds} seconds`);
const open = (night: 'yes' | 'no') =>
  Effect.andThen(adb(`cmd uimode night ${night}; am start -W -S -a android.settings.SETTINGS`), pause(5));
/** As before this change: a phone keeps its bar. */
const pinWithBar = pinScreen(shell, 'phone', console.log);
const prepare = prepareEmulator('Pixel_7', undefined, console.log);

const hold = Effect.scoped(
  Effect.gen(function* () {
    yield* (yield* prepare).pin;
    console.log('HELD');
    return yield* Effect.never;
  }),
);
/** A run that is killed while the bar is hidden. */
const killed = run(
  'node --disable-warning=ExperimentalWarning bar.ts hold > hold.log 2>&1 & pid=$!; until grep -q HELD hold.log; do sleep 0.5; done; kill -9 $pid; tail -1 hold.log',
);

const compare = Effect.fnUntraced(function* (name: string, night: 'yes' | 'no') {
  yield* Effect.scoped(
    Effect.gen(function* () {
      const ready = yield* prepare;
      yield* pinWithBar;
      yield* open(night);
      yield* look(`${name}-1-bar`);
      yield* ready.pin;
      yield* pause(3);
      yield* look(`${name}-2-hidden`);
      yield* pause(3);
      yield* look(`${name}-3-hidden-later`);
      yield* adb('cmd statusbar send-disable-flag none');
      yield* pause(3);
      yield* look(`${name}-4-back`);
    }),
  );
});

const trial = Effect.gen(function* () {
  console.log(yield* run('adb shell cmd statusbar help | grep -A12 send-disable-flag || true'));
  console.log(yield* run('for a in "home recents" none nonsense; do adb shell cmd statusbar send-disable-flag $a; echo "EXIT of $a: $?"; done; adb shell cmd statusbar nonsense; echo "EXIT of an unknown command: $?"'));
  const mode = yield* adb('settings get secure navigation_mode');
  console.log(`NAVIGATION MODE ${mode}`);
  yield* compare('light', 'no');
  yield* compare('dark', 'yes');

  yield* killed;
  yield* open('no');
  yield* look('killed-1');
  yield* run('adb emu avd snapshot save killed; adb shell cmd statusbar send-disable-flag none; adb emu avd snapshot load killed; sleep 5; adb wait-for-device');
  yield* look('killed-2-snapshot');
  yield* run('p=$(adb shell pidof com.android.systemui); adb shell su 0 kill $p; sleep 10');
  yield* pinWithBar;
  yield* open('no');
  yield* look('killed-3-new-status-bar');
  yield* Effect.scoped(Effect.flatMap(prepare, (ready) => ready.pin));
  yield* pinWithBar;
  yield* open('no');
  yield* look('killed-4-after-the-next-run');

  yield* killed;
  yield* run('adb reboot; sleep 10; adb wait-for-device; until [ "$(adb shell getprop sys.boot_completed)" = 1 ]; do sleep 1; done; sleep 15');
  yield* pinWithBar;
  yield* open('no');
  yield* look('killed-5-after-a-restart');

  const other = mode === '2' ? 'threebutton' : 'gestural';
  yield* adb(`cmd overlay enable-exclusive --category com.android.internal.systemui.navbar.${other}`);
  yield* pause(5);
  yield* compare(other, 'no');
  console.log('RESULT done');
});

runMain(process.argv[2] === 'hold' ? hold : trial);

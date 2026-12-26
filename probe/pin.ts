// Copied into packages/cli/src of a storydiff checkout: prepares the emulator and pins its screen as a capture does.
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
      console.log(`PINNED after ${Date.now() - started} ms`);
    }),
  ),
);

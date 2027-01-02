# ZeroFG source snapshot

This directory contains the engine of ZeroFG **v1.4.0** (`e642f8d`,
https://github.com/ZeroFGLabs/ZeroFG/releases/tag/v1.4.0): its `CMakeLists.txt`, `src/`, `include/`, `shaders/` and
`tools/compile_vulkan13_shader.py` are byte-identical to that commit (`SOURCE.md`, `.gitattributes` and `LICENSE` are this
tree's own). The prebuilt SPIR-V is the one the release ships. The snapshot before this one was `1e4b887` (v1.3.0); what each
release changed is in its release notes.

Over v1.3.0, for this host:
- `Interpolate` has a form that takes every phase of a pair in one call, and `PicturesTogether()` says how many one pass makes.
  The presenter's host uses it at x3 and x4: the first generated frame asked for brings the others, kept until they are asked for;
- the layered engine (`zerofg::Mode::kZero`) and `CreateInfo::zero_options` left the library;
- nothing to turn on: what 1.4 adds is the engine.

ZeroFG is `Apache-2.0 OR GPL-2.0-or-later`; it is used here under Apache-2.0, `LICENSE`.

No laboratory recordings, runtime binaries, device identifiers or experimental environment controls are included.

The host adapter in `integration/xenia/` is the thin adapter from the same
release's `host/xendroid/` directory. Xendroid's presenter owns recording order,
queue submission, synchronization, presentation and resource lifetimes.

Product mapping in this integration:

| User choice | Core mode |
|---|---|
| Off | Native Xendroid+ presentation |
| On, x2 / x3 / x4 | `zerofg::Mode::kReallyZero` (RZ+), N - 1 frames between two of the game's |

One interpolator serves the session, with per-flight descriptors. Recordings are
submitted serially in their recording order; an abandoned recording cannot be
followed by a retry using its retained history.

The engine is Apache-2.0; see `LICENSE`. Xenia-derived host integration files
outside this directory retain their original notices.

# Phase D - Liquid Glass UI Foundation

## Scope and integration status

The rebuilt app currently contains a single foundation screen. It has no
feature ViewModels, feature state flows, navigation graph, or working messaging,
discovery, contacts, groups, calls, or transfer interfaces. Phase D therefore
redesigns that existing screen and adds reusable, stateless UI primitives; it
does not recreate the recovered feature screens or imply they work.

The theme switch changes the appearance in the current UI session and is
saveable across normal Compose activity recreation. It is not backed by a
persisted user preference. Existing feature behavior, networking, security,
database, repository, and manifest code remain untouched.

## Design system

- **Identity:** LANCHAT wordmark and a simple gradient monogram; no copied
  platform assets.
- **Dark palette:** near-black blue charcoal surfaces, cool blue/cyan accents,
  translucent neutral borders, and soft success/warning/error tokens.
- **Light palette:** soft neutral background, frosted white surfaces, charcoal
  text, and restrained blue/teal accents.
- **Surface treatment:** centralized glass palette provides surface opacity,
  border, highlight, and status colors. The screen uses a subtle linear
  background gradient and layered translucent cards.
- **Typography:** centralized Android sans-serif Material typography with
  moderate hierarchy and sizes.
- **Theme switching:** a screen-level appearance control selects light or dark
  colors. Initial selection follows system appearance; the choice is not
  written to DataStore.

## Reusable Compose components

`ui/components/GlassComponents.kt` defines reusable, data-driven UI primitives:

- `GlassCard`, `GlassButton`, `GlassIconButton`, `GlassTopBar`
- `GlassSearchBar`, `GlassTextField`
- `GlassDialog`, `GlassBottomSheet`
- `GlassMessageBubble`, `GlassProfileCard`, `GlassStatusIndicator`
- `GlassTabBar`, `GlassBottomNavigation`, `GlassFloatingActionButton`
- `GlassSurfaceHighlight`

These are not connected to feature state or actions. Components that represent
messages, profiles, status, tabs, or destinations must only be used once real
application data and existing callbacks are available. In particular,
`GlassBottomNavigation` is not displayed because the rebuild has no supported
destinations or navigation graph.

## Screen changes

`ui/screens/FoundationScreen.kt` is a vertically scrollable, width-constrained
landing/foundation screen with:

- branded glass top bar and compact hero copy;
- a build-status card that explicitly says features are not connected;
- a working light/dark appearance switch;
- an explicit disclosure that messaging, discovery, contacts, groups, calls,
  and transfers are not implemented.

No conversations, peers, profiles, unread counts, delivery status, call
records, or transfer progress are fabricated.

## Motion, accessibility, and performance

- Selection colors in reusable tabs/navigation animate with
  `animateColorAsState`; the theme switch uses the platform Compose control.
- The layout uses scrolling, a centered maximum content width, flexible rows,
  and standard Compose dimensions to accommodate narrow and wide phones and
  font scaling.
- Interactive controls keep minimum touch dimensions; icon-button API requires
  an accessible description, and status controls expose semantic state.
- The screen respects the `Scaffold` content insets. No hardware-specific
  backdrop blur, RenderEffect, or continuously running animation is used.
  Translucent fills, borders, and gradients provide a low-cost fallback on
  Android 8+.

## Compatibility and remaining work

- No dependency, Gradle, manifest, Room schema, networking, crypto, repository,
  or business-logic changes were made.
- Removed a redundant API-27 navigation-bar appearance item from the base theme;
  the default is already dark, so this retains the same appearance while
  avoiding an API-26 compatibility lint error.
- Feature screens can only be reconstructed after the corresponding state,
  ViewModel, callbacks, and navigation contracts exist in the new project.
- Theme selection is not a persistent preference.
- The project was compiled and linted from the command line; no emulator or
  device was available for visual, small-screen, or runtime crash inspection.
- `lintDebug` completed with zero errors and 47 warnings, including existing
  dependency/tooling and missing-application-icon warnings.

## Files changed in Phase D

- `source/app/src/main/java/com/saketh/lanchat/MainActivity.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/components/GlassComponents.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/screens/FoundationScreen.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/theme/LanChatColors.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/theme/LanChatTheme.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/theme/LanChatTypography.kt`
- `source/app/src/main/res/values/themes.xml`
- `recovered/PHASE_D_UI_DESIGN.md`
- `recovered/RECOVERY_LOG.md`

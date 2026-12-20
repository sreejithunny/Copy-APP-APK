# Porter Auto Accepter — UI recreation v0.2

This project recreates the visible structure of the supplied Ride Accepter screenshots for Porter only:
- Home screen with a large ON/OFF control and Porter selection
- Malayalam settings screen with per-app enable switch
- Minimum fare stepper and ₹50/₹80/₹100 presets
- Maximum fare stepper
- Pickup-distance choices (1/2/3/5 km and Any)
- Maximum ride-distance control
- Ride-history date tabs and empty state
- Plan tab
- GitHub Actions workflow to build a debug APK

## Important
This is a visual/UI and settings recreation based on screenshots, not a full functional clone of the original app. The AccessibilityService is only a scaffold and intentionally does not read private order details or press Accept. Automatic acceptance must not be added unless Porter provides or permits an integration method. No public Porter order-acceptance API has been verified.

## Build
Upload the contents of this ZIP to the root of your GitHub repository, commit to `main`, then open Actions and run **Build Android APK**. Download the `porter-auto-accepter-debug` artifact after a successful run.

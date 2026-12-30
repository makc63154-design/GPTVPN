# GPTVPN

Android UI prototype for Redmi and other Android devices.

## Current prototype
- Dark GPTVPN interface.
- Server IP input directly below the Connect button.
- Server address is saved locally on the device.
- GitHub Actions workflow builds a debug APK and uploads it as an artifact.

## Important
This repository currently contains an interface prototype only. The Connect button does not create a VPN tunnel and the app does not route device traffic. A real VPN requires a properly configured, authorized VPN gateway and a supported secure tunnel protocol. This project is not designed to defeat network allowlists or bypass access controls.

## Build
Push to `main` or run **Build GPTVPN APK** manually from the Actions tab. Download the `GPTVPN-debug` artifact from a successful run.

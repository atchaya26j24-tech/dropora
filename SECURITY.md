# Security Policy

## Reporting Issues
If you discover a security vulnerability, please open a private report with the repository maintainers rather than disclosing it publicly.

## Credentials & API Keys
- **Do not commit** `google-services.json` with production secrets.
- Replace `YOUR_GOOGLE_MAPS_API_KEY` in `AndroidManifest.xml` locally or via build config / CI secrets.
- Restrict Google Maps API keys by Android package name (`com.dropora.app`) and SHA-1 fingerprint.

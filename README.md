# SchoolSmsGateway (Green theme)

This is a minimal, safe Android SMS Gateway app (dual-SIM support) with a green-themed UI.
It runs a local HTTP API on port 8080 and accepts requests:

    http://PHONE_IP:8080/send?to=9876543210&message=Hello&sim=1

## How to use with GitHub Actions (no Android Studio required)

1. Create a new GitHub repository (public is fine) named `SchoolSmsGateway`.
2. Upload the contents of this folder (all files and folders) to the repository root.
3. Push to the main branch.
4. GitHub Actions will run the workflow and build the APK.
5. After the job completes, download the artifact `SchoolSmsGateway-APK`.


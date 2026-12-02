# VJ Payment Alert

Android Studio project for sound alerts on Google Pay and PhonePe incoming-payment notifications.

## Build the APK
1. Open this folder in Android Studio.
2. Allow Gradle sync. Install Android SDK Platform 35 if prompted.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

## Setup on the phone
1. Install the APK.
2. Open VJ Payment Alert.
3. Tap **Enable Notification Access** and enable VJ Payment Alert in Android settings.
4. Tap **Test Alert Sound** to check audio.

## Important
- This app reads notification text only; it does not verify bank deposits or connect to your bank.
- Detection depends on the notification wording/language used by your GPay/PhonePe version. The current filter looks for phrases such as received/credited/sent you.
- Amount speech is best-effort and only works when an INR amount appears in the notification.
- Verify payments in the official app or bank account before handing over goods. Do not use this notification alert as proof of payment.

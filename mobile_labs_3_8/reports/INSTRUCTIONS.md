# What is left for you (labs 3-8)

## 1. Put the files in your repository
Unzip `mobile_labs_3_8.zip` into your `khai-mobile-programming` folder.

## 2. Run each lab
In Android Studio: **File > Open**, pick `lab3` (then `lab4` ... `lab8`, each is its own project),
wait for Gradle sync, press **Run**. If sync or build fails, send me the full error text.

A real phone or the emulator both work. On the emulator, open **Extended controls (...) > Virtual sensors**
and rotate the device so the sensor values change.

## 3. Take 18 screenshots, with exactly these names
`_design` = open `res/layout/activity_main.xml` in **Design** view and capture the window.

| Lab | labN_design.png | labN_run1.png | labN_run2.png |
|---|---|---|---|
| 3 | design view | purple dashboard | sensor list (tap the button) |
| 4 | design view | values, device still | values while rotating |
| 5 | design view | empty list | after adding 3-4 items |
| 6 | design view | first rows (after a few seconds) | more rows after tilting the device |
| 7 | design view | enter id and name, tap Save, then View | close the app fully, reopen, tap View |
| 8 | design view | type a value, tap Add | the same value in the Firebase console |

## 4. Firebase, needed for lab 8 only
Console labels may differ slightly from these.
1. Go to https://console.firebase.google.com and create a project (Analytics is not needed).
2. Add an **Android** app with package name `com.example.lab8`.
3. Download `google-services.json` and put it in `lab8/app/`.
4. Open **Realtime Database > Create database**, location *europe-west1*, **start in test mode**.
5. Copy the database URL shown above the data and paste it into
   `lab8/app/src/main/res/values/strings.xml`, replacing the value of `firebase_database_url`.
6. Sync Gradle and run.

Test mode lets anyone who has the URL read and write, and it expires (normally after 30 days).
Do not store anything personal there. `google-services.json` is excluded from git.

## 5. Finish the reports
Either send me the screenshots (and any code you changed) and I will insert them,
or paste them yourself over the yellow placeholders in `reports/Fomenko_labN.docx`.
Then export each report to PDF.

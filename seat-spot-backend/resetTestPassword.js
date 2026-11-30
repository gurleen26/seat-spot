
require("dotenv").config();

const { initializeApp, cert, getApps } = require("firebase-admin/app");
const { getAuth } = require("firebase-admin/auth");
const path = require("path");

const serviceAccountPath =
    process.env.FIREBASE_SERVICE_ACCOUNT_PATH ||
    path.join(__dirname, "serviceAccountKey.json");

const serviceAccount = require(serviceAccountPath);

const app = getApps().length
    ? getApps()[0]
    : initializeApp({
        credential: cert(serviceAccount)
    });

const auth = getAuth(app);

async function resetPassword() {
    try {
        const user = await auth.getUserByEmail(
            "testuser12345@example.com"
        );

        await auth.updateUser(user.uid, {
            password: "SeatSpotTest@2026"
        });

        console.log("Test password reset successfully.");
    } catch (error) {
        console.error("Password reset failed:", error.message);
    }
}

resetPassword();

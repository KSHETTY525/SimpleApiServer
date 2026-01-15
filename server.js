const express = require("express");
const mongoose = require("mongoose");
const bodyParser = require("body-parser");
const cors = require("cors");

const app = express();
app.use(cors());
app.use(bodyParser.json());

mongoose.connect("mongodb://127.0.0.1:27017/feedbackDB")
    .then(() => console.log("MongoDB Connected"))
    .catch(err => console.log(err));

const UserSchema = new mongoose.Schema({
    name: String,
    age: Number,
    gender: String,
    email: String,
    feedback: String
});

const User = mongoose.model("User", UserSchema);

//POST Api
app.post("/submit", async (req, res) => {
    const user = new User(req.body);
    await user.save();

    // 🔑 DUMMY TOKEN (for learning)
    const dummyToken = "dummy-token-" + Date.now();

    res.status(200).json({
        message: "Data Saved",
        token: dummyToken
    });
});

//GET Api
app.get("/user", async (req, res) => {

    // (Optional) Read token from header
    const token = req.headers.authorization;
    console.log("Received token:", token);

    const data = await User.find();
    res.status(200).json(data);
});

app.listen(3000, () => {
    console.log("Server running on port 3000");
});

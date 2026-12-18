import express from 'express'
import mysql2 from 'mysql2'
import cors from 'cors'

const app = express()
app.use(cors())
app.use(express.json())

const db = mysql2.createConnection({
    host: "localhost",
    user: "root",
    password: "Hema",
    database: "studdb"
})

db.connect(err => {
    if (err) {
        console.error("Database connection failed:", err)
        return
    }
    console.log("Connected to MySQL database")
})

app.post('/signup', (req, res) => {
    const sql = "INSERT INTO login(`name`,`email`,`password`) VALUES (?)"
    const values = [
        req.body.name,
        req.body.email,
        req.body.password
    ]
    db.query(sql, [values], (err, data) => {
        if (err) {
            console.error(err)
            return res.json({ message: "Error in signup server code" })
        }
        return res.json({ message: "Signup successful", data })
    })
})

app.post('/login', (req, res) => {
    const sql = "SELECT * FROM login WHERE `email`=? AND `password`=?"
    db.query(sql, [req.body.email, req.body.password], (err, data) => {
        if (err) {
            console.error(err)
            return res.json({ message: "Error in login code at server side" })
        }
        if (data.length > 0) {
            return res.json({ message: "Success" })
        } else {
            return res.json({ message: "Fail" })
        }
    })
})

app.listen(8081, () => {
    console.log("Server is listening at port 8081")
})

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

// GET all students
app.get('/', (req, res) => {
    const sql = "SELECT * FROM student";
    db.query(sql, (err, result) => {
        if (err) {
            return res.json({ msg: "Error inside server in display module on root axis" });
        }
        return res.json(result);
    })
})

// POST new student
app.post('/student', (req, res) => {
    const sql = "INSERT INTO student(`name`, `email`) VALUES(?)";
    const values = [req.body.name, req.body.email];

    db.query(sql, [values], (err, result) => {
        if (err) {
            return res.json(err);
        }
        return res.json(result);
    })
})

// GET student by ID
app.get('/read/:id', (req, res) => {
    const sql = "SELECT * FROM student WHERE id = ?";
    const id = req.params.id;
    db.query(sql, [id], (err, result) => {
        if (err) {
            return res.json({ msg: "Error inside server get module" });
        }
        return res.json(result);
    })
})

// UPDATE student by ID
app.put('/update/:id', (req, res) => {
    const sql = "UPDATE student SET name = ?, email = ? WHERE id = ?";
    const id = req.params.id;
    db.query(sql, [req.body.name, req.body.email, id], (err, result) => {
        if (err) {
            return res.json({ msg: "Error inside server put module" });
        }
        return res.json(result);
    })
})

// DELETE student by ID
app.delete('/delete/:id', (req, res) => {
    const sql = "DELETE FROM student WHERE id = ?";
    const id = req.params.id;
    db.query(sql, [id], (err, result) => {
        if (err) {
            return res.json({ msg: "Error inside server in delete module" });
        }
        return res.json(result);
    })
})

app.listen(8081, () => {
    console.log("Server is Listening at port 8081")
})

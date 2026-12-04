import express from 'express';
import pool from './db.js';
const app = express();

app.use(express.json());

app.get('/', (req, res) =>{
    res.send('Empty route, please use /students to get the list of students or /students to add a new student');
})


app.get('/courses', async (req, res) =>{
    try{
        const result = await pool.query('SELECT * FROM courses');
        res.json(result.rows);
    }catch(err){
        console.log('error occured while fetching courses:', err);
        res.status(500).send('Database error');
    }
});

app.get('/students', async (req, res) => {
     try {
    const result = await pool.query('SELECT * FROM student');
    res.json(result.rows);
  } catch (err) {
    console.error(err);
    res.status(500).send('Database error');
  }
});

app.post('/students', async (req, res) => {
    try {
        let {name, id} = req.body;
        await pool.query('INSERT INTO student (name, id) VALUES ($1, $2)', [name, id]);
        res.status(201).send('Student created');
    } catch (err) {
        console.error(err);
        res.status(500).send('Error creating student');
    }
});

/*app.get('/students/:id/courses', async (req, res) => {
    try{
        await result = pool.query()
    }
});*/                                                                // be sure to finish this route to get the courses of a student by their id


app.listen(3000, () => {
    console.log('server is running on port 3000');
});

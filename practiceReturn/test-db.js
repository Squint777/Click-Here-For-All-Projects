import pool from './db.js';
(async () => {
  try {
    const res = await pool.query('SELECT current_database(), current_user, now()');
    console.log(res.rows);
  } catch (err) {
    console.error('DB error:', err.message);
    process.exitCode = 1;
  } finally {
    await pool.end();
  }
})();

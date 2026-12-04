/**
 * Evidencia SENA: GA7-220501096-AA3-EV01
 * Aprendices: Luisa Cardona, Cristian Vergara - Ficha 3336212
 * Framework: Express.js | Base de Datos: MySQL | Estándar: camelCase y JSDoc
 */

const express = require('express');
const mysql = require('mysql2/promise');

const app = express();
app.use(express.json());

// Configuración de conexión a la base de datos MySQL
const conexionDb = mysql.createPool({
  host: 'localhost',
  user: 'root',
  password: '',
  database: 'proyecto_sena_adso'
});

/**
 * Consulta todos los usuarios registrados en la base de datos.
 */
app.get('/api/usuarios', async (req, res) => {
  try {
    const [usuarios] = await conexionDb.query('SELECT * FROM usuarios');
    res.status(200).json(usuarios);
  } catch (error) {
    res.status(500).json({ mensaje: 'Error al consultar usuarios', error: error.message });
  }
});

/**
 * Registra un nuevo usuario en la base de datos.
 */
app.post('/api/usuarios', async (req, res) => {
  const { nombre, correo, rol } = req.body;
  try {
    const sql = 'INSERT INTO usuarios (nombre, correo, rol) VALUES (?, ?, ?)';
    const [resultado] = await conexionDb.query(sql, [nombre, correo, rol || 'Usuario']);
    res.status(201).json({ mensaje: 'Usuario creado', id: resultado.insertId });
  } catch (error) {
    res.status(500).json({ mensaje: 'Error al guardar usuario', error: error.message });
  }
});

// Iniciar servidor web en el puerto 3000
app.listen(3000, () => {
  console.log('Servidor ejecutándose en http://localhost:3000');
});

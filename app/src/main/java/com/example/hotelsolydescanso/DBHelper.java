package com.example.hotelsolydescanso;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    // Nombre de la base de datos
    private static final String NOMBRE_BD = "hotel_sol_descanso.db";

    // Versión de la base de datos
    private static final int VERSION_BD = 1;


    // ==========================================
    // TABLA USUARIOS
    // ==========================================

    public static final String TABLA_USUARIOS = "usuarios";

    public static final String COL_IDENTIFICACION = "identificacion";
    public static final String COL_NOMBRES = "nombres";
    public static final String COL_APELLIDOS = "apellidos";
    public static final String COL_CARGO = "cargo";
    public static final String COL_CONTRASENA = "contrasena";


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public DBHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }


    // ==========================================
    // CREAR BASE DE DATOS
    // ==========================================

    @Override
    public void onCreate(SQLiteDatabase db) {

        String crearTablaUsuarios =
                "CREATE TABLE " + TABLA_USUARIOS + " (" +

                        COL_IDENTIFICACION + " TEXT PRIMARY KEY, " +
                        COL_NOMBRES + " TEXT NOT NULL, " +
                        COL_APELLIDOS + " TEXT NOT NULL, " +
                        COL_CARGO + " TEXT NOT NULL, " +
                        COL_CONTRASENA + " TEXT NOT NULL" +

                        ")";

        db.execSQL(crearTablaUsuarios);
    }


    // ==========================================
    // ACTUALIZAR BASE DE DATOS
    // ==========================================

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL(
                "DROP TABLE IF EXISTS " + TABLA_USUARIOS
        );

        onCreate(db);
    }


    // ==========================================
    // REGISTRAR USUARIO
    // ==========================================

    public boolean registrarUsuario(Usuario usuario) {

        SQLiteDatabase db = null;

        try {

            db = getWritableDatabase();

            ContentValues valores = new ContentValues();

            valores.put(
                    COL_IDENTIFICACION,
                    usuario.getIdentificacion()
            );

            valores.put(
                    COL_NOMBRES,
                    usuario.getNombres()
            );

            valores.put(
                    COL_APELLIDOS,
                    usuario.getApellidos()
            );

            valores.put(
                    COL_CARGO,
                    usuario.getCargo()
            );

            valores.put(
                    COL_CONTRASENA,
                    usuario.getContrasena()
            );


            long resultado = db.insert(
                    TABLA_USUARIOS,
                    null,
                    valores
            );


            return resultado != -1;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        } finally {

            if (db != null) {
                db.close();
            }
        }
    }


    // ==========================================
    // VERIFICAR SI EXISTE IDENTIFICACIÓN
    // ==========================================

    public boolean existeUsuario(String identificacion) {

        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {

            db = getReadableDatabase();

            cursor = db.query(
                    TABLA_USUARIOS,
                    new String[]{COL_IDENTIFICACION},
                    COL_IDENTIFICACION + " = ?",
                    new String[]{identificacion},
                    null,
                    null,
                    null
            );


            return cursor.moveToFirst();

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        } finally {

            if (cursor != null) {
                cursor.close();
            }

            if (db != null) {
                db.close();
            }
        }
    }


    // ==========================================
    // VALIDAR LOGIN
    // ==========================================

    public Usuario validarLogin(
            String identificacion,
            String contrasena
    ) {

        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {

            db = getReadableDatabase();


            String seleccion =
                    COL_IDENTIFICACION + " = ? AND " +
                            COL_CONTRASENA + " = ?";


            String[] argumentos = {
                    identificacion,
                    contrasena
            };


            cursor = db.query(
                    TABLA_USUARIOS,
                    null,
                    seleccion,
                    argumentos,
                    null,
                    null,
                    null
            );


            if (cursor.moveToFirst()) {

                String nombres = cursor.getString(
                        cursor.getColumnIndexOrThrow(
                                COL_NOMBRES
                        )
                );

                String apellidos = cursor.getString(
                        cursor.getColumnIndexOrThrow(
                                COL_APELLIDOS
                        )
                );

                String cargo = cursor.getString(
                        cursor.getColumnIndexOrThrow(
                                COL_CARGO
                        )
                );


                return new Usuario(
                        identificacion,
                        nombres,
                        apellidos,
                        cargo,
                        contrasena
                );
            }


        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            if (cursor != null) {
                cursor.close();
            }

            if (db != null) {
                db.close();
            }
        }


        return null;
    }

    // ==========================================
    // OBTENER USUARIO POR IDENTIFICACIÓN
    // ==========================================

    public Usuario obtenerUsuarioPorId(String identificacion) {
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = getReadableDatabase();
            cursor = db.query(
                    TABLA_USUARIOS,
                    null,
                    COL_IDENTIFICACION + " = ?",
                    new String[]{identificacion},
                    null,
                    null,
                    null
            );

            if (cursor.moveToFirst()) {
                String nombres = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRES));
                String apellidos = cursor.getString(cursor.getColumnIndexOrThrow(COL_APELLIDOS));
                String cargo = cursor.getString(cursor.getColumnIndexOrThrow(COL_CARGO));
                String contrasena = cursor.getString(cursor.getColumnIndexOrThrow(COL_CONTRASENA));

                return new Usuario(identificacion, nombres, apellidos, cargo, contrasena);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }
        return null;
    }




    // ACTUALIZAR PERFIL DESDE LA NUEVA PANTALLA
    public boolean actualizarPerfil(String identificacion, String nuevoNombre, String nuevaContrasena) {
        SQLiteDatabase db = null;

        try {
            db = getWritableDatabase();
            ContentValues valores = new ContentValues();
            valores.put(COL_NOMBRES, nuevoNombre);

            // Solo actualiza la contraseña si el usuario escribió una nueva
            if (nuevaContrasena != null && !nuevaContrasena.trim().isEmpty()) {
                valores.put(COL_CONTRASENA, nuevaContrasena);
            }

            int resultado = db.update(
                    TABLA_USUARIOS,
                    valores,
                    COL_IDENTIFICACION + " = ?",
                    new String[]{identificacion}
            );

            return resultado > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (db != null) db.close();
        }
    }
}

package apfel.mathias.gestor_datos;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    final BBDD_Helper mBDHelper = new BBDD_Helper(this);
    Button btInsert;
    EditText idText;
    EditText nText;
    EditText cText;
    EditText emaText;
    EditText telText;
    Cursor cAvan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btInsert = (Button) findViewById(R.id.btInsertar);
        idText = (EditText) findViewById(R.id.textId);
        nText = (EditText) findViewById(R.id.textNombre);
        cText = (EditText) findViewById(R.id.textApellido);
        emaText = (EditText) findViewById(R.id.textCorreo);
        telText = (EditText) findViewById(R.id.textTelefono);
    }

    // Muestra un Toast centrado (se repite en todos los métodos)
    private void mostrarMensaje(String mensaje) {
        Toast to = Toast.makeText(MainActivity.this, mensaje, Toast.LENGTH_LONG);
        to.setGravity(Gravity.CENTER, 0, 0);
        to.show();
    }

    // Vacía todos los campos
    private void limpiarCampos() {
        idText.setText("");
        nText.setText("");
        cText.setText("");
        emaText.setText("");
        telText.setText("");
    }

    public void insertar(View view) {
        // No dejamos registrar si falta algún campo
        if (idText.getText().toString().isEmpty() || nText.getText().toString().isEmpty()
                || cText.getText().toString().isEmpty() || emaText.getText().toString().isEmpty()
                || telText.getText().toString().isEmpty()) {
            mostrarMensaje(getString(R.string.msg_rellena));
            return;
        }

        SQLiteDatabase db = mBDHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Estruct_BBDD.COLUMN_NAME1, idText.getText().toString());
        values.put(Estruct_BBDD.COLUMN_NAME2, nText.getText().toString());
        values.put(Estruct_BBDD.COLUMN_NAME3, cText.getText().toString());
        values.put(Estruct_BBDD.COLUMN_NAME4, emaText.getText().toString());
        values.put(Estruct_BBDD.COLUMN_NAME5, telText.getText().toString());
        long nouRegId = db.insert(Estruct_BBDD.TABLE_NAME, null, values);

        // insert devuelve -1 si no se ha podido guardar (por ejemplo, ID repetido)
        if (nouRegId == -1) {
            mostrarMensaje(getString(R.string.msg_error_guardar, idText.getText().toString()));
        } else {
            mostrarMensaje(getString(R.string.msg_guardado, String.valueOf(nouRegId)));
        }
    }

    public void eliminar(View view) {
        SQLiteDatabase db = mBDHelper.getWritableDatabase();
        String seleccion = Estruct_BBDD.COLUMN_NAME1 + "=?";
        String[] selectionArgs = {idText.getText().toString()};
        int borrados = db.delete(Estruct_BBDD.TABLE_NAME, seleccion, selectionArgs);

        if (borrados > 0) {
            mostrarMensaje(getString(R.string.msg_eliminado, idText.getText().toString()));
            limpiarCampos();
        } else {
            mostrarMensaje(getString(R.string.msg_no_encontrado, idText.getText().toString()));
        }
    }

    public void actualizar(View view) {
        SQLiteDatabase db = mBDHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Estruct_BBDD.COLUMN_NAME2, nText.getText().toString());
        values.put(Estruct_BBDD.COLUMN_NAME3, cText.getText().toString());
        values.put(Estruct_BBDD.COLUMN_NAME4, emaText.getText().toString());
        values.put(Estruct_BBDD.COLUMN_NAME5, telText.getText().toString());
        String seleccion = Estruct_BBDD.COLUMN_NAME1 + "=?";
        String[] selectionArgs = {idText.getText().toString()};
        int actualizados = db.update(Estruct_BBDD.TABLE_NAME, values, seleccion, selectionArgs);

        if (actualizados > 0) {
            mostrarMensaje(getString(R.string.msg_actualizado, idText.getText().toString()));
        } else {
            mostrarMensaje(getString(R.string.msg_no_encontrado, idText.getText().toString()));
        }
    }

    public void borrar(View view) {
        limpiarCampos();
    }

    // Búsqueda por ID
    public void buscar(View view) {
        SQLiteDatabase db = mBDHelper.getReadableDatabase();
        String[] nomColumnes = {
                Estruct_BBDD.COLUMN_NAME1,
                Estruct_BBDD.COLUMN_NAME2,
                Estruct_BBDD.COLUMN_NAME3,
                Estruct_BBDD.COLUMN_NAME4,
                Estruct_BBDD.COLUMN_NAME5
        };
        String seleccion = Estruct_BBDD.COLUMN_NAME1 + "=?";
        String[] selectionArgs = {idText.getText().toString()};
        String sOrdre = Estruct_BBDD.COLUMN_NAME2 + " ASC";
        try {
            Cursor c = db.query(Estruct_BBDD.TABLE_NAME, nomColumnes, seleccion, selectionArgs, null, null, sOrdre);
            c.moveToFirst();
            nText.setText(c.getString(1));
            cText.setText(c.getString(2));
            emaText.setText(c.getString(3));
            telText.setText(c.getString(4));
            c.close();
            mostrarMensaje(getString(R.string.msg_encontrado, idText.getText().toString()));
        } catch (Exception e) {
            mostrarMensaje(getString(R.string.msg_no_encontrado, idText.getText().toString()));
        }
    }

    // Búsqueda avanzada: busca por apellido y guarda el resultado en cAvan
    public void buscarContacto(View view) {
        SQLiteDatabase db = mBDHelper.getReadableDatabase();
        String[] nomColumnes = {
                Estruct_BBDD.COLUMN_NAME1,  // id
                Estruct_BBDD.COLUMN_NAME2,  // nombre
                Estruct_BBDD.COLUMN_NAME3,  // apellidos
                Estruct_BBDD.COLUMN_NAME4,  // correo
                Estruct_BBDD.COLUMN_NAME5   // telefono
        };
        String seleccion = Estruct_BBDD.COLUMN_NAME3 + " like ? ";
        String[] selectionArgs = {"%" + cText.getText().toString() + "%"};
        String sOrdre = Estruct_BBDD.COLUMN_NAME2 + " ASC";

        // Si había una búsqueda anterior, cerramos su cursor
//        if (cAvan != null) {
//            cAvan.close();
//        }
        cAvan = db.query(Estruct_BBDD.TABLE_NAME, nomColumnes, seleccion, selectionArgs, null, null, sOrdre);

        if (cAvan.moveToFirst()) {
            mostrarRegistroActual();
            int nEncontrados = cAvan.getCount();
            mostrarMensaje(getString(R.string.msg_encontrados, nEncontrados));
        } else {
            mostrarMensaje(getString(R.string.msg_sin_coincidencias));
            limpiarCampos();
        }
    }

    public void anterior(View view) {
        if (!hayBusqueda()) {
            return;
        }
        cAvan.moveToPrevious();
        if (cAvan.isBeforeFirst()) {
            mostrarMensaje(getString(R.string.msg_primero));
            cAvan.moveToFirst();
        }
        mostrarRegistroActual();
    }

    public void siguiente(View view) {
        if (!hayBusqueda()) {
            return;
        }
        cAvan.moveToNext();
        if (cAvan.isAfterLast()) {
            mostrarMensaje(getString(R.string.msg_ultimo));
            cAvan.moveToLast();
        }
        mostrarRegistroActual();
    }

    // Comprueba que se ha hecho una búsqueda avanzada con resultados (si no, la app petaría)
    private boolean hayBusqueda() {
        if (cAvan == null || cAvan.getCount() == 0) {
            mostrarMensaje(getString(R.string.msg_busca_antes));
            return false;
        }
        return true;
    }

    // Pone en pantalla el registro donde está el cursor cAvan
    private void mostrarRegistroActual() {
        idText.setText(cAvan.getString(cAvan.getColumnIndexOrThrow(Estruct_BBDD.COLUMN_NAME1)));
        nText.setText(cAvan.getString(cAvan.getColumnIndexOrThrow(Estruct_BBDD.COLUMN_NAME2)));
        cText.setText(cAvan.getString(cAvan.getColumnIndexOrThrow(Estruct_BBDD.COLUMN_NAME3)));
        emaText.setText(cAvan.getString(cAvan.getColumnIndexOrThrow(Estruct_BBDD.COLUMN_NAME4)));
        telText.setText(cAvan.getString(cAvan.getColumnIndexOrThrow(Estruct_BBDD.COLUMN_NAME5)));
    }

    public void salir(View view) {
        finish();
    }

    @Override
    protected void onDestroy() {
        if (cAvan != null) {
            cAvan.close();
        }
        mBDHelper.close();
        super.onDestroy();
    }
}

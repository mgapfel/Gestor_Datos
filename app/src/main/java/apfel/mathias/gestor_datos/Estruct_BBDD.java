package apfel.mathias.gestor_datos;

public class Estruct_BBDD {
    public static final String TABLE_NAME = "CONTACTS";
    public static final String COLUMN_NAME1 = "Id";
    public static final String COLUMN_NAME2 = "Nom";
    public static final String COLUMN_NAME3 = "Cognoms";
    public static final String COLUMN_NAME4 = "email";
    public static final String COLUMN_NAME5 = "telefon";
    public static final String TEXT_TYPE = " TEXT";
    public static final String INTEGER_TYPE = " INTEGER";
    public static final String COMMA_SEP = ",";
    public static final String SQL_CREATE_ENTRIES = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "(" +
            COLUMN_NAME1 + INTEGER_TYPE + " PRIMARY KEY," +
            COLUMN_NAME2 + TEXT_TYPE + COMMA_SEP + COLUMN_NAME3 + TEXT_TYPE + COMMA_SEP + COLUMN_NAME4 + TEXT_TYPE +
            COMMA_SEP + COLUMN_NAME5 + TEXT_TYPE + ")";
    public static final String SQL_DELETE_ENTRIES = " DROP TABLE IF EXISTS " + TABLE_NAME;
}

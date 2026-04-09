import java.lang.reflect.Field;

public class LeitorTabela {

    public static void lerTabela(Class<?> classe) {

        if (!classe.isAnnotationPresent(Tabela.class)) {
            System.out.println(classe.getSimpleName() + " não tem @Tabela");
            return;
        }

        Tabela tabela = classe.getAnnotation(Tabela.class);
        System.out.println("Classe   : " + classe.getSimpleName());
        System.out.println("Tabela   : " + tabela.value());
        System.out.println();

        Field[] campos = classe.getDeclaredFields();
        System.out.println("Colunas detectadas:");

        StringBuilder sql = new StringBuilder("CREATE TABLE " + tabela.value() + " (\n");

        for (Field campo : campos) {
            campo.setAccessible(true);

            String nomeCampo = campo.getName();
            String tipoCampo = mapearTipo(campo.getType());

            System.out.println("  - " + nomeCampo + " (" + campo.getType().getSimpleName() + ") → " + tipoCampo);
            sql.append("  ").append(nomeCampo).append(" ").append(tipoCampo).append(",\n");
        }

        sql.deleteCharAt(sql.lastIndexOf(","));
        sql.append(");");

        System.out.println();
        System.out.println("SQL gerado automaticamente:");
        System.out.println(sql);
    }

    private static String mapearTipo(Class<?> tipo) {
        if (tipo == int.class || tipo == Integer.class) return "INT";
        if (tipo == String.class)                        return "VARCHAR(255)";
        if (tipo == boolean.class || tipo == Boolean.class) return "BOOLEAN";
        if (tipo == double.class || tipo == Double.class)   return "DOUBLE";
        return "TEXT";
    }
}

package modelo;

import java.util.ArrayList;
import java.util.List;

public class Logica {
    private static final List<Estudiante> listaEstudiantes = new ArrayList<>();
    private static final List<Curso> listaCursos = new ArrayList<>();

    static {
        listaEstudiantes.add(new Estudiante("123", "Eric Barreto", "eric@mail.com"));
        listaCursos.add(new Curso("ADSO01", "Desarrollo Software", "80"));
    }

    public static Estudiante buscarEstudiante(String d) {
        for (Estudiante e : listaEstudiantes) {
            if (e.getDocumento().trim().equalsIgnoreCase(d.trim())) {
                return e;
            }
        }
        return null;
    }

    public static Curso buscarCurso(String cod) {
        for (Curso c : listaCursos) {
            if (c.getCodigo().trim().equalsIgnoreCase(cod.trim())) {
                return c;
            }
        }
        return null;
    }

    public static void registrarEstudiante(String d, String n, String c) {
        listaEstudiantes.add(new Estudiante(d, n, c));
    }

    public static void registrarCurso(String cod, String nom, String hrs) {
        listaCursos.add(new Curso(cod, nom, hrs));
    }

    public static boolean eliminarEstudiante(String d) {
        Estudiante e = buscarEstudiante(d);
        if (e != null) {
            listaEstudiantes.remove(e);
            return true;
        }
        return false;
    }

    public static boolean eliminarCurso(String cod) {
        Curso c = buscarCurso(cod);
        if (c != null) {
            listaCursos.remove(c);
            return true;
        }
        return false;
    }
    public static String validarAcceso(String usuario, String clave) {
        if ("admin".equals(usuario) && "admin123".equals(clave)) {
            return "ADMIN";
        }
        if ("estu".equals(usuario) && "estu123".equals(clave)) {
            return "ESTUDIANTE";
        }
        return "ERROR";
    }
}

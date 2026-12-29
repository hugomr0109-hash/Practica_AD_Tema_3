package es.studium.hibernate;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class VideojuegosManager {

    private static final SessionFactory SESSION_FACTORY = iniciarSessionFactory();

    private static SessionFactory iniciarSessionFactory() {
        try {
            return new Configuration()
                    .addAnnotatedClass(Videojuegos.class)
                    .configure()
                    .buildSessionFactory();
        } catch (Exception e) {
            System.out.println("Error al iniciar Hibernate: " + e.getMessage());
            return null;
        }
    }

    private static Session getSession() {
        return SESSION_FACTORY.openSession();
    }

    public static void crear(Videojuegos v) {
        if (v == null || v.getTitulo().equals("") || v.getPlataforma().equals("") || v.getPrecio() < 0) {
            System.out.println("Datos no validos. Revisa titulo, plataforma y precio.");
            return;
        }
        Session sessionObj = getSession();
        Transaction tx = sessionObj.beginTransaction();
        try {
            sessionObj.persist(v);
            tx.commit();
            System.out.println("Videojuego con ID: " + v.getIdVideojuego()
                    + " - Titulo: " + v.getTitulo()
                    + " - Plataforma: " + v.getPlataforma()
                    + " - Precio: " + v.getPrecio()
                    + " se ha insertado correctamente en la base de datos.");
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error al insertar: " + e.getMessage());
        } finally {
            sessionObj.close();
        }
    }

    public static List<Videojuegos> leer() {
        String consulta = "FROM " + Videojuegos.class.getName();
        Session sessionObj = getSession();
        List<Videojuegos> listaResultado = new ArrayList<Videojuegos>();
        try {
            listaResultado = sessionObj.createQuery(consulta, Videojuegos.class).list();
            for (Videojuegos v : listaResultado) {
                System.out.println(v.getIdVideojuego() + " - " + v.getTitulo()
                        + " - " + v.getPlataforma() + " - " + v.getPrecio());
            }
        } catch (Exception e) {
            System.out.println("Error al leer: " + e.getMessage());
        } finally {
            sessionObj.close();
        }
        return listaResultado;
    }

    public static Videojuegos get(int id) {
        Session session = getSession();
        Videojuegos v = null;
        try {
            v = session.get(Videojuegos.class, id);
        } catch (Exception e) {
            System.out.println("Error al consultar por ID: " + e.getMessage());
        } finally {
            session.close();
        }
        return v;
    }

    public static void actualizar(Videojuegos v) {
        if (v == null || v.getTitulo().equals("") || v.getPlataforma().equals("") || v.getPrecio() < 0) {
            System.out.println("Datos no validos. Revisa titulo, plataforma y precio.");
            return;
        }
        Session sessionObj = getSession();
        Transaction transObj = sessionObj.beginTransaction();
        try {
            sessionObj.merge(v);
            transObj.commit();
            System.out.println("Actualizado correctamente el videojuego de ID: " + v.getIdVideojuego());
        } catch (Exception e) {
            transObj.rollback();
            System.out.println("Error al actualizar: " + e.getMessage());
        } finally {
            sessionObj.close();
        }
    }

    public static void eliminar(Videojuegos v) {
        Session sessionObj = getSession();
        Transaction transObj = sessionObj.beginTransaction();
        try {
            Videojuegos entidad = sessionObj.get(Videojuegos.class, v.getIdVideojuego());
            if (entidad != null) {
                sessionObj.remove(entidad);
                transObj.commit();
                System.out.println("Eliminado correctamente el videojuego de ID: " + v.getIdVideojuego());
            } else {
                transObj.rollback();
                System.out.println("No existe el videojuego de ID: " + v.getIdVideojuego());
            }
        } catch (Exception e) {
            transObj.rollback();
            System.out.println("Error al eliminar: " + e.getMessage());
        } finally {
            sessionObj.close();
        }
    }
}
package com.mycompany.hibernate;

import com.mycompany.hibernate.modelo.Amarre;
import com.mycompany.hibernate.modelo.Barco;
import com.mycompany.hibernate.modelo.Mantenimiento;
import com.mycompany.hibernate.modelo.Regata;
import com.mycompany.hibernate.modelo.TipoMantenimiento;
import com.mycompany.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        // ════════════════════════════════════════════
        // 1. CREAR OBJETOS (estado TRANSIENT)
        // ════════════════════════════════════════════

        // Barcos
        Barco barco1 = new Barco();
        barco1.setNombre("Estrella del Mar");
        barco1.setTipo("Velero");
        barco1.setEslora(12);
        barco1.setManga(4);
        barco1.setCapacidad(8);

        Barco barco2 = new Barco();
        barco2.setNombre("Rayo Azul");
        barco2.setTipo("Motor");
        barco2.setEslora(15);
        barco2.setManga(5);
        barco2.setCapacidad(10);

        // Amarres
        Amarre amarre1 = new Amarre();
        amarre1.setUbicacion("A-1");
        amarre1.setPrecio(1500.0);
        amarre1.setProfundidad(5);
        amarre1.setLongitud(14);
        amarre1.setElectricidad(true);

        Amarre amarre2 = new Amarre();
        amarre2.setUbicacion("B-3");
        amarre2.setPrecio(2000.0);
        amarre2.setProfundidad(7);
        amarre2.setLongitud(18);
        amarre2.setElectricidad(true);

        // Regata
        Regata regata = new Regata();
        regata.setNombre("Copa Mediterráneo");
        regata.setLugar("Mar Mediterráneo");
        regata.setFecha(new Date());
        regata.setDistancia(100);

        // Mantenimientos (TRANSIENT, todavía sin barco asignado)
        Mantenimiento mantenimiento1 = new Mantenimiento();
        mantenimiento1.setFecha(LocalDate.now().minusMonths(3));
        mantenimiento1.setTipo(TipoMantenimiento.MECANICA);
        mantenimiento1.setDescripcion("Cambio de aceite y filtros");
        mantenimiento1.setCoste(new BigDecimal("220.50"));
        mantenimiento1.setTaller("Náutica del Puerto");
        mantenimiento1.setRealizado(true);

        Mantenimiento mantenimiento2 = new Mantenimiento();
        mantenimiento2.setFecha(LocalDate.now().minusMonths(1));
        mantenimiento2.setTipo(TipoMantenimiento.CASCO);
        mantenimiento2.setDescripcion("Antifouling");
        mantenimiento2.setCoste(new BigDecimal("450.00"));
        mantenimiento2.setTaller("Varadero del Puerto");
        mantenimiento2.setRealizado(true);

        // ════════════════════════════════════════════
        // 2. ESTABLECER RELACIONES (todavía TRANSIENT)
        // ════════════════════════════════════════════

        // 1:1 Barco ↔ Amarre (bidireccional)
        barco1.setAmarre(amarre1);
        amarre1.setBarco(barco1);

        barco2.setAmarre(amarre2);
        amarre2.setBarco(barco2);

        // N:M Barco ↔ Regata
        barco1.getRegatas().add(regata);
        barco2.getRegatas().add(regata);

        // 1:N Barco → Mantenimientos — usamos el helper bidireccional
        // (visto en Cap 5): se ocupa de poner m.setBarco(barco1) por nosotros
        barco1.addMantenimiento(mantenimiento1);
        barco1.addMantenimiento(mantenimiento2);

        // ════════════════════════════════════════════
        // 3. PERSISTIR (TRANSIENT → PERSISTENT)
        // ════════════════════════════════════════════

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            // Al persistir barco1, gracias a cascade=ALL en sus relaciones,
            // se guardan automáticamente: amarre1 (1:1) y los mantenimientos mantenimiento1, mantenimiento2 (1:N)
            session.persist(barco1);
            session.persist(barco2);
            session.persist(regata);

            transaction.commit();

            System.out.println("✅ Datos guardados correctamente.");
            System.out.println("   Barco 1 ID: " + barco1.getId() +
                    ", mantenimientos: " + barco1.getMantenimientos().size());
            System.out.println("   Barco 2 ID: " + barco2.getId());
            System.out.println("   Regata ID: " + regata.getId());
        }
        // Al cerrar la sesión: PERSISTENT → DETACHED

        System.out.println("✅ Sesión cerrada. Los objetos ahora están DETACHED.");
    }
}
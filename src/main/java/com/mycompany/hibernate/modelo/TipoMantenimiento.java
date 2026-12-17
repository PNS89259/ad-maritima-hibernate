package com.mycompany.hibernate.modelo;

/**
 * Categorías posibles de un mantenimiento de barco.
 * Se persiste como STRING (no ORDINAL) para evitar que un reordenamiento
 * del enum corrompa los datos guardados.
 */
public enum TipoMantenimiento {
    MECANICA,
    CASCO,
    VELAS,
    ELECTRONICA,
    ELECTRICIDAD,
    INTERIOR,
    SEGURIDAD,
    OTRO
}
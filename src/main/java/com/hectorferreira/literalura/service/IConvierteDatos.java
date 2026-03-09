package com.hectorferreira.literalura.service;

public interface IConvierteDatos {
    // Usamos genericos para que este metodo pueda devolver cualquier tipo de clase (Record)
    <T> T obtenerDatos(String json, Class<T> clase);
}
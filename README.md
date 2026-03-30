## Sistema de Biblioteca en Java

Este proyecto implementa **herencia, polimorfismo y sobrecarga de metodos** en un caso de estudio de gestion bibliotecaria.

## Jerarquia de clases

- `Usuario` (superclase)
  - `UsuarioRegular`
  - `UsuarioPremium`
- `Libro` (superclase)
  - `LibroFisico`
  - `LibroDigital`

## Polimorfismo implementado

- `Usuario#getLimitePrestamo()` se sobreescribe por tipo de usuario.
- `Usuario#mostrarInformacion()` e `informarSituacion()` se sobreescriben en subclases.
- `Libro#mostrarInformacion()` se sobreescribe para material fisico y digital.
- `Libro#estaDisponible()` se sobreescribe en `LibroDigital` para manejar licencias.

## Sobrecarga implementada

- `Usuario#tomarPrestado()` y `Usuario#tomarPrestado(Libro libro)`.
- `Usuario#informarSituacion()` y `Usuario#informarSituacion(String contexto)`.
- `Biblioteca#agregarLibro(Libro)` y `Biblioteca#agregarLibro(Libro... libros)`.
- `Biblioteca#registrarUsuario(Usuario)` y `Biblioteca#registrarUsuario(Usuario... usuarios)`.
- `Biblioteca#prestarLibro(Libro, Usuario)` y `Biblioteca#prestarLibro(Libro, Usuario, int diasPrestamo)`.

## Justificacion de diseno

Se modelaron las reglas comunes en superclases (`Usuario` y `Libro`) para evitar duplicacion y facilitar mantenimiento. Las variaciones de comportamiento se trasladaron a subclases mediante `override`, permitiendo extender el sistema sin cambiar la logica central de `Biblioteca`.

## Ejecucion

```powershell
javac -d bin src\*.java
java -cp bin Main
```

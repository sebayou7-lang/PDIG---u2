# Proyecto: Mejora de la Aplicación de Gestión de Contactos

## Propósito del Proyecto
El objetivo de este proyecto fue mejorar la **aplicación de Gestión de Contactos**, haciendo la interfaz más **intuitiva**, **accesible** y **multilingüe**. Se optimizó el diseño visual y se implementó soporte para tres idiomas: **Español**, **Inglés** y **Portugués**, con el fin de mejorar la experiencia del usuario.

## Enfoque Técnico y Metodología
Se utilizó **Java Swing** para la interfaz gráfica, y **ResourceBundle** para gestionar la internacionalización. La metodología ágil permitió realizar ajustes rápidos en el diseño y la funcionalidad de la aplicación mediante un proceso iterativo de desarrollo y pruebas.

## Descripción del Proceso de Desarrollo
- **Clase `Ventana`:** Se creó la ventana principal extendiendo `JFrame`, gestionando los elementos visuales y los eventos mediante `ResourceBundle` para cambiar el idioma de la interfaz.
- **Método `initComponents()`:** Organiza los componentes gráficos utilizando un diseño absoluto con `setLayout(null)`.

## Desafíos y Soluciones
- **Internacionalización:** Se implementó **`ResourceBundle`** para permitir la selección de idioma entre **Español**, **Inglés** y **Portugués**, aunque la funcionalidad está parcialmente implementada.
- **Personalización de la interfaz:** Se añadió un **`JButton`** con **`JColorChooser`** para permitir a los usuarios cambiar el color de los campos de texto, mejorando la personalización de la interfaz.

## Análisis de la Arquitectura
El proyecto sigue el patrón **Modelo-Vista-Controlador (MVC)**, asegurando una separación clara entre la lógica de negocio, la interfaz de usuario y los eventos de interacción.

## Futuras Mejoras
- Ampliar el soporte multilingüe.
- Optimizar la interfaz para mayor adaptabilidad a diferentes dispositivos.
- Integrar la aplicación con servicios en la nube para sincronizar contactos.


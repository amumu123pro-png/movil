# 🏢 AforixApp

**AforixApp** es una aplicación móvil desarrollada en **Kotlin** con **Jetpack Compose**, que permite **registrar locales comerciales, controlar el aforo máximo y visualizar reportes**.  
El proyecto se desarrolló en **4 semanas**, aplicando buenas prácticas de planificación, control de versiones y documentación.

---

## 🚀 Funcionalidades principales

✅ Registro de nuevos locales (nombre, dirección, aforo y horarios).  
✅ Visualización de locales registrados en un panel.  
✅ Sección de reportes (en desarrollo).  
✅ Navegación dinámica entre pantallas con estados recordados.  

---

## 🧠 Planificación Semanal

### 📅 Semana 1 — Análisis y Diseño
- Definición del objetivo del proyecto y alcance funcional.  
- Bocetos de pantallas principales (menú, registro, panel y reportes).  
- Configuración del repositorio GitHub y estructura inicial del proyecto.  
- Creación del tema de colores en **Material 3**.  
- **Commit principal:** `init: estructura base del proyecto y tema inicial.`

---

### ⚙️ Semana 2 — Implementación del Registro de Locales
- Desarrollo del modelo `Local`.  
- Creación de la pantalla `RegistrarLocalScreen`.  
- Validación de campos de texto.  
- Pruebas iniciales en emulador.  
- **Commit destacado:** `feature: agregar pantalla de registro de locales.`

---

### 📋 Semana 3 — Panel de Locales y Navegación
- Implementación de `PanelDeLocalesScreen`.  
- Integración del flujo entre pantallas con `mutableStateOf`.  
- Prueba completa de flujo: Menú → Registro → Panel.  
- Mejoras en el diseño con **Column** y **Spacer**.  
- **Commit destacado:** `feature: panel de locales funcional y navegación estable.`

---

### 📊 Semana 4 — Reportes y Documentación
- Creación de la pantalla `ReporteScreen`.  
- Documentación técnica (README y comentarios en código).  
- Pruebas finales del flujo de pantallas.  
- Subida del repositorio final a GitHub.  
- **Commit final:** `docs: agregar README detallado y limpieza final de código.`

---

## 🧩 Arquitectura del proyecto

El proyecto sigue una estructura modular simple:


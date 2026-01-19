# Sistema de Gestión de Inventario (Refactorizado)

## 📋 Descripción del Proyecto
Este proyecto es el resultado de la refactorización de un sistema legado de gestión de inventarios. El objetivo fue aplicar **Técnicas de Calidad de Software** para transformar un código con deuda técnica (listas paralelas, ausencia de POO, nombres confusos) en una solución robusta, mantenible y testeable.


## 🚀 Mejoras Implementadas (Antes vs. Después)

| Característica | Código Original (Legado) | Código Refactorizado |
| :--- | :--- | :--- |
| **Modelo de Datos** | Listas paralelas (`List products, quantities...`) | Clase Modelo `Product` (POO) |
| **Validaciones** | Inexistentes (permitía precios negativos) | Validaciones en Constructor (Defensive Programming) |
| **Pruebas** | 0% Cobertura | >80% Cobertura con JUnit 5 |
| **Automatización** | Manual | Pipeline CI/CD Automatizado |

## 📊 Cómo ejecutar el proyecto

mvn clean verify
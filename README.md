# 🦸 Voting System Backend

Este proyecto es un **sistema de votaciones inspirado en las votaciones de To Be Hero X**.  
Fue desarrollado por diversión, por lo que algunos aspectos como **validaciones y autenticación son básicos**.

> [NOTE!]
> Este sistema está enlazado a la Base de Datos de este [repositorio](https://github.com/gersonvidal/voting-system-database-tbhx). 
> Es decir, las configuraciones para conectarse están ligadas a las propuestas en ese repositorio.

## 🚀 Funcionalidades principales

- 📊 Ver la lista de héroes ordenada por número de votos (ranking global).  
- 🗳️ Votar por un héroe (los usuarios tienen un saldo limitado de votos para repartir).  
- 🔄 Quitar/revocar todos los votos previamente asignados.  
- 🏆 Ranking de los votantes por héroe.

## 📂 Estructura del proyecto

- `controllers/` → Endpoints REST.  
- `services/` → Lógica de negocio y generación de DTOs.  
- `repositories/` → Consultas a la base de datos usando Spring Data JPA.  
- `domain/` → Entidades y DTOs.  

## ▶️ Cómo ejecutar el proyecto

1. **Clonar** el repositorio  
   
   ```bash
   git clone https://github.com/gersonvidal/voting-system-backend-tbhx.git
   
   cd voting-system-backend-tbhx
   ```

2. **Levantar** la Base de Datos (pasos en su repositorio, link en la primera sección)

3. **Ejecutar** la aplicación

   ```bash
   ./mvnw spring-boot:run
   ```

La API se levantará en:
`http://localhost:8080`

# Project Title

A brief description of what this project does and who it's for

# 🚀 Sistema de Gestión FreeLance - Guía de Endpoints

## 🔌 Configuración Base
**URL Base:** `http://localhost:8092/freelance-sistema/api`

---

## 📋 Endpoints CRUD Principales

### 👥 Clientes
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/clientes` | - |
| GET | `/v1/clientes/{id}` | - |
| POST | `/v1/clientes` | ```json {"name": "Empresa", "email": "contacto@empresa.com", "phone": "502 1234 5678", "company": "Empresa SA", "address": "Dirección"}``` |
| PUT | `/v1/clientes/{id}` | ```json {"name": "Empresa Actualizada", "email": "nuevo@email.com", "phone": "502 9876 5432", "company": "Empresa Actualizada", "address": "Nueva Dirección"}``` |
| DELETE | `/v1/clientes/{id}` | - |

### 💼 FreeLancers
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/freelancers` | - |
| GET | `/v1/freelancers/{id}` | - |
| POST | `/v1/freelancers` | ```json {"name": "Juan Pérez", "email": "juan@dev.com", "phone": "+502 1234 5678", "skills": "Java, Spring Boot", "hourlyRate": 75.00}``` |
| PUT | `/v1/freelancers/{id}` | ```json {"name": "Juan Pérez Actualizado", "email": "juan.nuevo@dev.com", "phone": "+502 9876 5432", "skills": "Java, Spring Boot, React", "hourlyRate": 85.00}``` |
| DELETE | `/v1/freelancers/{id}` | - |

### 🏗 Proyectos
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/proyectos` | - |
| GET | `/v1/proyectos/{id}` | - |
| POST | `/v1/proyectos` | ```json {"title": "App Móvil", "description": "Desarrollo app", "status": "PLANNED", "startDate": "2025-10-15T09:00:00", "deadline": "2025-12-15T18:00:00", "budget": 5000.00, "clientId": 1}``` |
| PUT | `/v1/proyectos/{id}` | ```json {"title": "App Móvil Actualizada", "description": "Descripción actualizada", "startDate": "2025-10-15T09:00:00", "deadline": "2025-12-20T18:00:00", "budget": 5500.00, "clientId": 1, "status": "IN_PROGRESS"}``` |
| DELETE | `/v1/proyectos/{id}` | - |

### ✅ Tareas
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/tareas` | - |
| GET | `/v1/tareas/{id}` | - |
| POST | `/v1/tareas` | ```json {"title": "Desarrollo API", "description": "Implementar endpoints", "status": "IN_PROGRESS", "estimatedHours": 60, "actualHours": 15, "startDate": "2025-10-15T08:00:00", "endDate": "2025-10-30T18:00:00", "projectId": 2, "freelancerId": 2}``` |
| PUT | `/v1/tareas/{id}` | ```json {"title": "Desarrollo API Actualizado", "description": "Descripción actualizada", "estimatedHours": 70, "startDate": "2025-10-15T08:00:00", "status": "IN_PROGRESS", "projectId": 2, "freelancerId": 2}``` |
| DELETE | `/v1/tareas/{id}` | - |

### 📝 Contratos
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/contratos` | - |
| GET | `/v1/contratos/{id}` | - |
| POST | `/v1/contratos` | ```json {"contractNumber": "CTR-2024-001", "terms": "Términos del contrato", "type": "HOURLY", "status": "ACTIVE", "agreedAmount": 25000.00, "signedDate": "2024-03-01T09:00:00", "endDate": "2024-06-01T18:00:00", "projectId": 4, "freelancerId": 4}``` |
| PUT | `/v1/contratos/{id}` | ```json {"contractNumber": "CTR-2024-001-MOD", "terms": "Términos actualizados", "type": "FIXED_PRICE", "agreedAmount": 28000.00, "signedDate": "2024-03-01T09:00:00", "status": "ACTIVE", "projectId": 4, "freelancerId": 4}``` |
| DELETE | `/v1/contratos/{id}` | - |

**Tipos:** `HOURLY, FIXED_PRICE, MILESTONE, MIXED`  
**Estados:** `ACTIVE, COMPLETED, SUSPENDED, CANCELLED, UNDER_NEGOTIATION`

### 🧾 Facturas
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/facturas` | - |
| GET | `/v1/facturas/{id}` | - |
| POST | `/v1/facturas` | ```json {"invoiceNumber": "FAC-2024-1001", "issueDate": "2024-03-01T09:00:00", "dueDate": "2024-04-01T18:00:00", "subtotal": 15000.00, "tax": 1800.00, "total": 16800.00, "notes": "Factura por servicios", "status": "PENDING", "type": "PROFORMA", "projectId": 4, "clientId": 2}``` |
| PUT | `/v1/facturas/{id}` | ```json {"invoiceNumber": "FAC-2024-1001-MOD", "issueDate": "2024-03-01T09:00:00", "dueDate": "2024-04-05T18:00:00", "status": "PARTIALLY_PAID", "subtotal": 16000.00, "tax": 1920.00, "notes": "Factura actualizada", "projectId": 4, "clientId": 2}``` |
| DELETE | `/v1/facturas/{id}` | - |

### 💰 Pagos
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/pagos` | - |
| GET | `/v1/pagos/{id}` | - |
| POST | `/v1/pagos` | ```json {"invoiceNumber": "FAC-001", "amount": 1000.50, "status": "PENDING", "method": "BANK_TRANSFER", "dueDate": "2025-10-20T10:00:00", "notes": "Pago por servicios", "projectId": 1, "clientId": 1}``` |
| PUT | `/v1/pagos/{id}` | ```json {"amount": 1200.75, "method": "PAYPAL", "dueDate": "2025-10-25T10:00:00", "status": "PAID", "notes": "Pago actualizado", "projectId": 1, "clientId": 1, "invoiceId": 1}``` |
| DELETE | `/v1/pagos/{id}` | - |

### 📋 Items de Factura
| Método | Endpoint | Body JSON |
|--------|----------|-----------|
| GET | `/v1/items-factura` | - |
| GET | `/v1/items-factura/{id}` | - |
| POST | `/v1/items-factura` | ```json {"description": "Desarrollo módulo", "quantity": 1, "unitPrice": 5000.00, "totalPrice": 5000.00, "invoiceId": 1, "taskId": 4}``` |
| PUT | `/v1/items-factura/{id}` | ```json {"description": "Desarrollo módulo actualizado", "quantity": 2, "unitPrice": 5500.00, "taskId": 4}``` |
| DELETE | `/v1/items-factura/{id}` | - |

---

## 🚀 Funcionalidades Especiales

### 🔔 Notificaciones a FreeLancers
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| **GET** | `/v1/alertas/freelancers/{id}` | Obtiene alertas personalizadas para un freelancer |

### 📊 Visualización del Progreso
| Método | Endpoint | Body JSON | Descripción |
|--------|----------|-----------|-------------|
| **GET** | `/v1/proyectos/{id}/progreso` | - | Consultar progreso actual del proyecto |
| **POST** | `/v1/proyectos/{id}/recalcular-progreso` | ```json {} ``` | Recalcular progreso del proyecto |

### ⏰ Registro de Horas
| Método | Endpoint | Body JSON | Descripción |
|--------|----------|-----------|-------------|
| **PUT** | `/v1/tareas/{id}/horas` | ```json { "horasReales": 350, "notas": "Complejidad técnica mayor a la esperada" } ``` | Registrar horas reales trabajadas |
| **GET** | `/v1/tareas/{id}/comparativa-horas` | - | Comparar horas reales vs estimadas |

### 📢 Notificaciones a Empresas
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| **GET** | `/v1/alertas/clientes/{id}` | Obtiene alertas específicas para un cliente |

### 🚨 Alertas del Sistema
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| **GET** | `/v1/alertas/sistema` | Obtiene todas las alertas del sistema |

---

## 🧪 Secuencia de Pruebas Recomendada

### FASE 1: Estado Inicial
| Orden | Método | Endpoint | Descripción |
|-------|--------|----------|-------------|
| 1.1 | **GET** | `/v1/alertas/sistema` | Ver estado general del sistema |
| 1.2 | **GET** | `/v1/alertas/freelancers/1` | Ver alertas del FreeLancer 1 |
| 1.3 | **GET** | `/v1/alertas/clientes/1` | Ver alertas del Cliente 1 |
| 1.4 | **GET** | `/v1/proyectos/5/progreso` | Ver progreso del proyecto 5 |
| 1.5 | **GET** | `/v1/tareas/1/comparativa-horas` | Ver comparativa de horas tarea 1 |

### FASE 2: Actualizar Tareas
| Orden | Método | Endpoint | Body JSON | Descripción |
|-------|--------|----------|-----------|-------------|
| 2.1 | **PUT** | `/v1/tareas/7` | ```json { "title": "Desarrollo Frontend", "description": "Implementar interfaz", "estimatedHours": 100, "startDate": "2025-09-20T09:00:00", "status": "COMPLETED", "projectId": 5, "freelancerId": 3 } ``` | Completar tarea 7 |
| 2.2 | **POST** | `/v1/proyectos/5/recalcular-progreso` | ```json {} ``` | Recalcular progreso proyecto 5 |
| 2.3 | **PUT** | `/v1/tareas/1/horas` | ```json { "horasReales": 350, "notas": "Complejidad técnica mayor" } ``` | Registrar sobrepaso de horas |
| 2.4 | **GET** | `/v1/tareas/1/comparativa-horas` | - | Ver comparativa actualizada |
| 2.5 | **GET** | `/v1/alertas/freelancers/1` | - | Ver alertas actualizadas FreeLancer |

### FASE 3: Actualizar Proyectos
| Orden | Método | Endpoint | Body JSON | Descripción |
|-------|--------|----------|-----------|-------------|
| 3.1 | **PUT** | `/v1/proyectos/1` | ```json { "title": "Portal Web CRÍTICO", "description": "Rediseño urgente", "startDate": "2025-09-01T10:00:00", "deadline": "2025-10-12T16:00:00", "budget": 35000.00, "clientId": 5, "status": "IN_PROGRESS" } ``` | Hacer proyecto próximo a vencer |
| 3.2 | **GET** | `/v1/alertas/clientes/5` | - | Ver alertas del cliente 5 |

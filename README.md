# 🛒 Ejercicio 3 – Cálculo del precio total de compra con descuentos y gestión de stock

---

## 🎯 Objetivos del ejercicio
1. **Identificar los datos** que el sistema necesita para representar un producto y su venta, definiendo su **nombre**, **tipo** y **descripción**.
2. **Comprender la lógica de cálculo** del **precio total** aplicando descuentos por **categoría** y por **cantidad**, y la **actualización de stock** (venta y recarga).

---

## 📜 Contexto de negocio
La tienda **Aurora Retail** vende productos con un **precio unitario**, un **nombre** y un **stock disponible en tienda**.  
Cada compra incluye una **cantidad** solicitada por el cliente. El **precio total** de la compra puede disminuir por dos factores:

- **Descuento por categoría del producto** (según la categoría asignada al producto).
- **Descuento por cantidad** (según el número de unidades que se compren).

Además:
- **Cada vez que se vende**, el **stock disminuye** en la cantidad vendida.
- **Se puede recargar el stock** (operación de inventario).
- **No se puede vender más de lo que hay** en stock (si no alcanza, **la venta no se realiza**).

---

## 📏 Reglas de negocio
- **Categorías y descuento por categoría**:
    - **Básica** → 0%
    - **Silver** → 5%
    - **Gold** → 10%
    - **Platinum** → 15%
- **Descuento por cantidad** (por unidades en una sola compra):
    - 1–9 → 0%
    - 10–19 → 5%
    - 20–49 → 10%
    - 50 o más → 15%
- **Combinación de descuentos**: aplicar **secuencialmente** (multiplicativo), sobre el **precio unitario**:  
- - **Stock**:
- **Venta**: solo se ejecuta si `cantidad_solicitada ≤ stock_disponible`. Si no, **se rechaza** (no cambia el stock, total = 0).
- **Recarga**: aumenta el stock según la cantidad recargada.
- **Moneda**: manejar importes con **dos decimales**.

---
@
## 🧩 Objetivo 1 — Identificación de datos

### 📌 Instrucciones
Antes de calcular, **enumere los datos** necesarios para modelar producto, descuentos, compra y stock. Para cada dato, defina:
1. **Nombre propuesto**
2. **Tipo de dato**
3. **Descripción**

| # | Nombre propuesto | Tipo de dato | Descripción |
|---|------------------|--------------|-------------|
| 1 |                  |              |             |
| 2 |                  |              |             |
| 3 |                  |              |             |
| 4 |                  |              |             |
| 5 |                  |              |             |
| 6 |                  |              |             |
| 7 |                  |              |             |
| 8 |                  |              |             |

### 💡 Tips para reconocer los atributos
- **Entradas**: nombre del producto, precio, categoría, stock inicial, cantidad a comprar, cantidades de recarga.
- **Reglas**: tablas de descuentos por categoría y por cantidad.
- **Resultados**: total de la compra, nuevo stock (tras venta o recarga), indicador de venta aceptada/rechazada.
- **Restricciones**: no vender más del stock; redondeo a dos decimales.

---

## 🧮 Objetivo 2 — Situaciones para resolver en papel

**Consigna:**  
Para cada caso, complete la tabla calculando el **total de la compra** y el **stock final**. Si la venta no procede por falta de stock, marque **“Venta rechazada”** y no modifique el stock. Cuando haya **recarga**, aplíquela como una operación independiente que **aumenta el stock**.

> Use **dos decimales** en los importes.

---

**Situación 1**  
Producto: “Cuaderno A5” — Categoría: **Básica** — Precio unitario: **$5.00** — Stock inicial: **12**  
Operación: **Vender 3 unidades**

| Precio unit. | Categoría | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock inicial | Stock final |
|-------------:|-----------|--------------:|---------:|---------------:|-------------------:|-------------:|--------------:|-----------:|
|              |           |               |          |                |                    |              |               |            |

---

**Situación 2**  
Producto: “Audífonos Lite” — Categoría: **Silver** — Precio unitario: **$20.00** — Stock inicial: **15**  
Operación: **Vender 10 unidades**

| Precio unit. | Categoría | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock inicial | Stock final |
|-------------:|-----------|--------------:|---------:|---------------:|-------------------:|-------------:|--------------:|-----------:|
|              |           |               |          |                |                    |              |               |            |

---

**Situación 3**  
Producto: “Mochila Pro” — Categoría: **Gold** — Precio unitario: **$45.00** — Stock inicial: **18**  
Operación: **Vender 20 unidades** (verifique la restricción de stock)

| Precio unit. | Categoría | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock inicial | ¿Venta? | Stock final |
|-------------:|-----------|--------------:|---------:|---------------:|-------------------:|-------------:|--------------:|:-------:|-----------:|
|              |           |               |          |                |                    |              |               |         |            |

> Si `Venta = rechazada`, el **Total compra = 0** y el **Stock final = Stock inicial**.

---

**Situación 4**  
Producto: “Teclado Mecánico” — Categoría: **Platinum** — Precio unitario: **$80.00** — Stock inicial: **9**  
Operaciones (en orden):
1) **Recargar stock: +6**
2) **Vender 10 unidades**

| Paso | Operación            | Precio unit. | Categoría  | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock antes | Stock después |
|----:|-----------------------|--------------:|------------|--------------:|---------:|---------------:|-------------------:|-------------:|------------:|--------------:|
| 1   | Recarga (+6)          |               |            |               |          |                |                    |              |             |               |
| 2   | Venta (10 unidades)   |               |            |               |          |                |                    |              |             |               |

---

**Situación 5**  
Producto: “Memoria USB 64GB” — Categoría: **Silver** — Precio unitario: **$12.00** — Stock inicial: **30**  
Operaciones (en orden):
1) **Vender 12 unidades**
2) **Vender 8 unidades**
3) **Recargar stock: +5**
4) **Vender 15 unidades**

| Paso | Operación             | Precio unit. | Categoría | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock antes | ¿Venta? | Stock después |
|----:|------------------------|--------------:|-----------|--------------:|---------:|---------------:|-------------------:|-------------:|------------:|:------:|--------------:|
| 1   | Venta (12 unidades)    |               |           |               |          |                |                    |              |             |        |               |
| 2   | Venta (8 unidades)     |               |           |               |          |                |                    |              |             |        |               |
| 3   | Recarga (+5)           |               |           |               |          |                |                    |              |             |  —     |               |
| 4   | Venta (15 unidades)    |               |           |               |          |                |                    |              |             |        |               |

---
- 
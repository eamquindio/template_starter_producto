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
- **Stock**:
- **Venta**: solo se ejecuta si `cantidad_solicitada ≤ stock_disponible`. Si no, **se rechaza** (no cambia el stock, total = 0).
- **Recarga**: aumenta el stock según la cantidad recargada.
- **Moneda**: manejar importes con **dos decimales**.

---

## 🧩 Objetivo 1 — Identificación de datos

### 📌 Instrucciones
Antes de calcular, **enumere los datos** necesarios para modelar producto, descuentos, compra y stock. Para cada dato, defina:
1. **Nombre propuesto** (cómo lo llamaría).
2. **Tipo de dato** (según su criterio).
3. **Descripción** (para qué se usa ese dato).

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
Para cada caso, complete la tabla calculando el **total de la compra** y el **stock final**. Si la venta no procede por falta de stock, marque **"Venta rechazada"** y no modifique el stock. Cuando haya **recarga**, aplíquela como una operación independiente que **aumenta el stock**.

> Use **dos decimales** en los importes.

---

**Situación 1**  
Producto: "Cuaderno A5" — Categoría: **Básica** — Precio unitario: **$5.00** — Stock inicial: **12**  
Operación: **Vender 3 unidades**

| Precio unit. | Categoría | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock inicial | Stock final |
|-------------:|-----------|--------------:|---------:|---------------:|-------------------:|-------------:|--------------:|-----------:|
|              |           |               |          |                |                    |              |               |            |

---

**Situación 2**  
Producto: "Audífonos Lite" — Categoría: **Silver** — Precio unitario: **$20.00** — Stock inicial: **15**  
Operación: **Vender 10 unidades**

| Precio unit. | Categoría | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock inicial | Stock final |
|-------------:|-----------|--------------:|---------:|---------------:|-------------------:|-------------:|--------------:|-----------:|
|              |           |               |          |                |                    |              |               |            |

---

**Situación 3**  
Producto: "Mochila Pro" — Categoría: **Gold** — Precio unitario: **$45.00** — Stock inicial: **18**  
Operación: **Vender 20 unidades** (verifique la restricción de stock)

| Precio unit. | Categoría | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock inicial | ¿Venta? | Stock final |
|-------------:|-----------|--------------:|---------:|---------------:|-------------------:|-------------:|--------------:|:-------:|-----------:|
|              |           |               |          |                |                    |              |               |         |            |

> Si `Venta = rechazada`, el **Total compra = 0** y el **Stock final = Stock inicial**.

---

**Situación 4**  
Producto: "Teclado Mecánico" — Categoría: **Platinum** — Precio unitario: **$80.00** — Stock inicial: **9**  
Operaciones (en orden):
1) **Recargar stock: +6**
2) **Vender 10 unidades**

| Paso | Operación            | Precio unit. | Categoría  | % Desc. Cat. | Cantidad | % Desc. Cant. | Precio unit. final | Total compra | Stock antes | Stock después |
|----:|-----------------------|--------------:|------------|--------------:|---------:|---------------:|-------------------:|-------------:|------------:|--------------:|
| 1   | Recarga (+6)          |               |            |               |          |                |                    |              |             |               |
| 2   | Venta (10 unidades)   |               |            |               |          |                |                    |              |             |               |

---

**Situación 5**  
Producto: "Memoria USB 64GB" — Categoría: **Silver** — Precio unitario: **$12.00** — Stock inicial: **30**  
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

## 💻 Objetivo 3 — Implementación en Java

### 📋 Lo que debes hacer

Ahora que has identificado los datos necesarios y practicado los cálculos en papel, es momento de implementar la solución en Java.

#### 1. **Localiza la clase a implementar**
Navega hasta el archivo:
```
src/main/java/edu/eam/ingesoft/fundamentos/producto/logica/Producto.java
```

#### 2. **Implementa los atributos**
Basándote en tu análisis del Objetivo 1, declara los atributos privados que identificaste como necesarios para representar:
- La información básica del producto (nombre, precio, categoría)
- El estado del inventario (stock disponible)
- Considera: ¿necesitas atributos para almacenar descuentos o estos se calculan dinámicamente?

#### 3. **Implementa el constructor**
Crea un constructor que reciba los parámetros necesarios para inicializar un objeto Producto con toda la información requerida.

#### 4. **Implementa los métodos de cálculo**
Programa la lógica para:
- `calcularPrecioTotal(int cantidad)`: Debe calcular el precio aplicando descuentos secuenciales y validar stock
- `vender(int cantidad)`: Debe actualizar el stock si la venta es posible
- `recargarStock(int cantidad)`: Debe aumentar el stock disponible

#### 5. **Implementa getters y setters**
Crea los métodos de acceso necesarios para todos los atributos.

### 🧪 Verificación

#### Pruebas unitarias
El proyecto incluye 15 pruebas automatizadas que verificarán tu implementación:
```bash
mvn test
```

#### Interfaz gráfica
Prueba tu implementación con la interfaz Swing incluida:
```bash
mvn clean compile exec:java -Dexec.mainClass="edu.eam.ingesoft.fundamentos.producto.gui.ProductoGUI"
```

#### Programa de consola
También puedes probar con los casos de ejemplo en consola:
```bash
mvn clean compile exec:java -Dexec.mainClass="org.example.Main"
```

### ⚠️ Consideraciones importantes

1. **Tipos de datos**: Reflexiona sobre qué tipo usar para precios (¿int, float, double?)
2. **Validaciones de stock**: No permitas ventas si no hay suficiente inventario
3. **Aplicación de descuentos**: Los descuentos se aplican secuencialmente: primero categoría, luego cantidad
4. **Precisión decimal**: Usa redondeo para manejar dos decimales en los importes
5. **Comparaciones**: Recuerda validar stock antes de cualquier operación de venta

### 🎯 Criterios de éxito

Tu implementación será exitosa cuando:
- ✅ Todas las pruebas unitarias pasen (100/100 puntos)
- ✅ La interfaz gráfica funcione correctamente con tu lógica
- ✅ Los cálculos coincidan con los que hiciste en papel en el Objetivo 2
- ✅ Se respeten todas las reglas de negocio (descuentos secuenciales, validación de stock)

---

## 🚀 Pasos para comenzar

1. **Clona el repositorio** (si aún no lo has hecho)
2. **Abre el proyecto** en tu IDE favorito (IntelliJ IDEA recomendado)
3. **Completa los objetivos 1 y 2** en papel antes de programar
4. **Implementa la clase Producto** siguiendo las instrucciones del Objetivo 3
5. **Ejecuta las pruebas** para verificar tu solución
6. **Sube tus cambios** a GitHub cuando todo funcione correctamente

¡Éxito en tu implementación! 🎉
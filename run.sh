#!/bin/bash
echo "Compilando y ejecutando la aplicación..."
mvn clean compile exec:java -Dexec.mainClass="edu.eam.ingesoft.fundamentos.producto.gui.ProductoGUI"
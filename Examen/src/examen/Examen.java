/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen;

import javax.swing.JOptionPane;

/**
 *
 * @author dani1
 */
public class Examen {

    public Examen(String nombreExamen, String cedulaExamen, String codigoExamen, String sucursalExamen, boolean tieneVehiculo) {
    }
    private static String getNombreMes(int numMes){
 String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
 return meses[numMes -1];
    }
private static int validarMes(String mensaje){
    int mes = 0;
    boolean valido = false;
    while(!valido){
    try {
                String input = JOptionPane.showInputDialog(null, mensaje + " (1-12):");
                if (input == null) return -1; // Opción de salida
                mes = Integer.parseInt(input);
                if (mes >= 1 && mes <= 12) {
                    valido = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Error: El número de mes debe estar entre 1 y 12.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido.");
            }
        }
        return mes;
 }
 private static int solicitarEntero(String mensaje) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            try {
                String input = JOptionPane.showInputDialog(null, mensaje);
                if (input == null) return -1;
                valor = Integer.parseInt(input);
                valido = true;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número entero válido.");
            }
        }
        return valor;
    }
    private static double solicitarDouble(String mensaje) {
        double valor = 0.0;
        boolean valido = false;
        while (!valido) {
            try {
                String input = JOptionPane.showInputDialog(null, mensaje);
                if (input == null) return -1.0;
                valor = Double.parseDouble(input);
                valido = true;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un monto válido.");
            }
        }
        return valor;
    }
    public static void main(String[] args) {
        
        
        JOptionPane.showMessageDialog(null, "--- REGISTRO DE AGENTE DE VENTAS ---");
        String nombreExamen = JOptionPane.showInputDialog(null, "Ingrese el nombre del agente:");
        String cedulaExamen = JOptionPane.showInputDialog(null, "Ingrese la cédula del agente:");
        String codigoExamen = JOptionPane.showInputDialog(null, "Ingrese el código del agente:");
        String sucursalExamen = JOptionPane.showInputDialog(null, "Ingrese la sucursal del agente:");
        
        int vehiculoOpcion = JOptionPane.showConfirmDialog(null, "¿El agente tiene vehículo propio?", "Vehículo Propio", JOptionPane.YES_NO_OPTION);
        boolean tieneVehiculo = (vehiculoOpcion == JOptionPane.YES_OPTION);
        
int mesNumero = validarMes("Ingrese el número de mes a registrar (1=Enero, 12=Diciembre)");
        if (mesNumero == -1) return; // Salida anticipada
        String mesNombre = getNombreMes(mesNumero);
        
       
       Examen examen = new Examen (nombreExamen, cedulaExamen, codigoExamen, sucursalExamen, tieneVehiculo);

        int contadorFacturas = 0;
        boolean continuar = true;
        
        JOptionPane.showMessageDialog(null, "--- REGISTRO DE FACTURAS PARA " + nombreExamen + " en " + mesNombre + " ---");
        
        while (continuar) {
 int salir = JOptionPane.showConfirmDialog(null, "¿Desea registrar una nueva factura?", "Registro de Facturas", JOptionPane.YES_NO_OPTION);
            if (salir == JOptionPane.NO_OPTION) {
                continuar = false;
                break;
            }
            
 String nombreCliente = JOptionPane.showInputDialog(null, "Factura #" + (contadorFacturas + 1) + "\nIngrese el nombre del cliente:");
            String cedulaCliente = JOptionPane.showInputDialog(null, "Factura #" + (contadorFacturas + 1) + "\nIngrese la cédula del cliente:");
            String codigoFactura = JOptionPane.showInputDialog(null, "Factura #" + (contadorFacturas + 1) + "\nIngrese el código de factura:");
            
            double monto = solicitarDouble("Factura #" + (contadorFacturas + 1) + "\nIngrese el monto de la factura:");
            if (monto == -1.0) continue; 
            
            
            int numElectricos = solicitarEntero("Factura #" + (contadorFacturas + 1) + "\nIngrese la cantidad de productos eléctricos (0 o más):");
            if (numElectricos == -1) continue;
            
            int numAutomotrices = solicitarEntero("Factura #" + (contadorFacturas + 1) + "\nIngrese la cantidad de productos automotrices (0 o más):");
            if (numAutomotrices == -1) continue;
            
            int numConstruccion = solicitarEntero("Factura #" + (contadorFacturas + 1) + "\nIngrese la cantidad de productos de construcción (0 o más):");
            if (numConstruccion == -1) continue;
       
            Factura factura = new Factura(nombreCliente, cedulaCliente, codigoFactura, monto, numElectricos, numAutomotrices, numConstruccion);
            factura.calcularComisionYPuntos(); 
            examen.acumularFactura(factura);   
            contadorFacturas++;
        }
         examen.calcularBonoExtra();
        String mensajeResultado = "--- REPORTE FINAL DE VENTAS ---\n\n" +
                                  "El Agente Vendedor: " + examen.getNombre() + 
                                  " código: " + examen.getCodigo() + 
                                  " en el mes de " + mesNombre + ".\n" +
                                  "\n• Vendió un total de: $" + String.format("%.2f", examen.getTotalVendido()) + 
                                  " en facturas\n" +
                                  "• Obtuvo un total en comisiones de: $" + String.format("%.2f", examen.getTotalComisiones()) + "\n" +
                                  "\n• " + (examen.isLogroBonoExtra() ? "¡El agente vendedor SI logro el objetivo de llegar al BONO EXTRA!" : 
                                  "El agente vendedor NO logró el objetivo de llegar al BONO EXTRA.") + "[span_35](end_span)\n" +
                                  "• Puntos obtenidos por el vendedor: " + examen.getPuntosObtenidos() + "[span_36](end_span)\n" +
                                  "• El Agente Vendedor " + (examen.isTieneVehiculoPropio() ? "SI" : "NO") + " cuenta con vehículo propio[span_37](end_span)\n" +
                                  "• Sucursal: " + examen.getSucursal();
        
        JOptionPane.showMessageDialog(null, mensajeResultado, "Resultado de Comisiones y Puntos", JOptionPane.INFORMATION_MESSAGE);
    }

    private void calcularBonoExtra() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private String getNombre() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private String getCodigo() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private Object[] getTotalVendido() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private Object[] getTotalComisiones() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private String getPuntosObtenidos() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private boolean isLogroBonoExtra() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private boolean isTieneVehiculoPropio() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private String getSucursal() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    private void acumularFactura(Factura factura) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}

   







  
    
    
        
    


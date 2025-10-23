/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen;

/**
 *
 * @author dani1
 */
public class Factura {
private String nombreCliente;
    private String cedulaCliente;
    private String codigoFactura;
    private double montoFactura;
    private int objElectricos;
    private int objAutomotrices;
    private int objConstruccion;
    
    private double comisionFactura;
    private int puntosFactura;
    
    public Factura(String nombreCliente, String cedulaCliente, String codigoFactura, double montoFactura,
                   int objElectricos, int objAutomotrices, int objConstruccion) {
        this.nombreCliente = nombreCliente;
        this.cedulaCliente = cedulaCliente;
        this.codigoFactura = codigoFactura;
        this.montoFactura = montoFactura;
        this.objElectricos = objElectricos;
        this.objAutomotrices = objAutomotrices;
        this.objConstruccion = objConstruccion;
        
        this.comisionFactura = 0.0;
        this.puntosFactura = 0;
    }

    public void calcularComisionYPuntos() {
        double comisionPorcentual = 0.0;
        int puntos = 0;
        boolean aplicaBonoTriple = false;

        if (objElectricos > 0 && objAutomotrices > 0 && objConstruccion > 0) {
            comisionPorcentual += 0.10; 
            puntos += 3; 
            aplicaBonoTriple = true;
        }

       
        if (!aplicaBonoTriple) {
            if (objElectricos >= 3) {
                comisionPorcentual += 0.04;
            } else {
                comisionPorcentual += 0.02;
            }
            puntos += 1;

            if (objAutomotrices > 4) {
                comisionPorcentual += 0.04; 
            } else {
                comisionPorcentual += 0.02; 
            }
            puntos += 1; 
            if (objConstruccion > 0) {
                comisionPorcentual += 0.08;
                puntos += 2;
            }
        }
        
        
        if (montoFactura > 50000) 
            comisionPorcentual += 0.05; 
            puntos += 1;
        }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCedulaCliente() {
        return cedulaCliente;
    }

    public void setCedulaCliente(String cedulaCliente) {
        this.cedulaCliente = cedulaCliente;
    }

    public String getCodigoFactura() {
        return codigoFactura;
    }

    public void setCodigoFactura(String codigoFactura) {
        this.codigoFactura = codigoFactura;
    }

    public double getMontoFactura() {
        return montoFactura;
    }

    public void setMontoFactura(double montoFactura) {
        this.montoFactura = montoFactura;
    }

    public int getObjElectricos() {
        return objElectricos;
    }

    public void setObjElectricos(int objElectricos) {
        this.objElectricos = objElectricos;
    }

    public int getObjAutomotrices() {
        return objAutomotrices;
    }

    public void setObjAutomotrices(int objAutomotrices) {
        this.objAutomotrices = objAutomotrices;
    }

    public int getObjConstruccion() {
        return objConstruccion;
    }

    public void setObjConstruccion(int objConstruccion) {
        this.objConstruccion = objConstruccion;
    }

    public double getComisionFactura() {
        return comisionFactura;
    }

    public void setComisionFactura(double comisionFactura) {
        this.comisionFactura = comisionFactura;
    }

    public int getPuntosFactura() {
        return puntosFactura;
    }

    public void setPuntosFactura(int puntosFactura) {
        this.puntosFactura = puntosFactura;
    }
      
        
        
    }

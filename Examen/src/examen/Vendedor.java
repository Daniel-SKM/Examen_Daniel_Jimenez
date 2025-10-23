/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen;

/**
 *
 * @author dani1
 */
public class Vendedor {
    private String nombre;
    private String cedula;
    private String codigo;
    private String sucursal;
    private boolean tieneVehiculoPropio;
    
    private double totalVendido;
    private double totalComision;
    private int putnosObtenidos;
    private int cantidadeFacturas;
    private boolean logroBonoExtra;
    
 public Vendedor(String nombre, String cedula, String codigo, String sucursal, boolean tieneVehiculoPropio) {
       this.nombre = nombre;
       this.cedula = cedula;
       this.codigo = codigo;
       this.sucursal = sucursal; 
       this.tieneVehiculoPropio = tieneVehiculoPropio;
       
       this.totalVendido = 0.0;
       this.totalComision = 0.0;
       this.putnosObtenidos = 0;
       this.cantidadeFacturas = 0;
       this.logroBonoExtra = false;
 }
public void acumularFacturas(Factura factura){
    this.totalVendido += factura.getMontoFactura();
    this.totalComision += factura.getComisionFactura();
    this.putnosObtenidos += factura.getPuntosFactura();
    this.cantidadeFacturas++;
}       
public void calcularBonoExtra(){
    if (this.cantidadeFacturas > 3 ||this.totalVendido > 300000){
    this.totalComision += 20000;
    this.logroBonoExtra = true;
    }
}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    public boolean isTieneVehiculoPropio() {
        return tieneVehiculoPropio;
    }

    public void setTieneVehiculoPropio(boolean tieneVehiculoPropio) {
        this.tieneVehiculoPropio = tieneVehiculoPropio;
    }

    public double getTotalVendido() {
        return totalVendido;
    }

    public void setTotalVendido(double totalVendido) {
        this.totalVendido = totalVendido;
    }

    public double getTotalComision() {
        return totalComision;
    }

    public void setTotalComision(double totalComision) {
        this.totalComision = totalComision;
    }

    public int getCantidadeFacturas() {
        return cantidadeFacturas;
    }

    public void setCantidadeFacturas(int cantidadeFacturas) {
        this.cantidadeFacturas = cantidadeFacturas;
    }

    public boolean isLogroBonoExtra() {
        return logroBonoExtra;
    }

    public void setLogroBonoExtra(boolean logroBonoExtra) {
        this.logroBonoExtra = logroBonoExtra;
    }
 }
 
 


package modelo;

import java.math.BigDecimal;
import java.sql.Date;

public class Ingreso {
    private int id;
    private int usuarioId;
    private int medioIngresoId;
    private String medioIngresoNombre;
    private BigDecimal monto;
    private String descripcion;
    private Date fecha;
    
    public Ingreso() {
    }
    
    public Ingreso(int usuarioId, int medioIngresoId, BigDecimal monto, String descripcion, Date fecha) {
        this.usuarioId = usuarioId;
        this.medioIngresoId = medioIngresoId;
        this.monto = monto;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getUsuarioId() {
        return usuarioId;
    }
    
    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    public int getMedioIngresoId() {
        return medioIngresoId;
    }
    
    public void setMedioIngresoId(int medioIngresoId) {
        this.medioIngresoId = medioIngresoId;
    }
    
    public String getMedioIngresoNombre() {
        return medioIngresoNombre;
    }
    
    public void setMedioIngresoNombre(String medioIngresoNombre) {
        this.medioIngresoNombre = medioIngresoNombre;
    }
    
    public BigDecimal getMonto() {
        return monto;
    }
    
    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}


package modelo;

import java.math.BigDecimal;
import java.sql.Date;

public class Gasto {
    private int id;
    private int usuarioId;
    private int motivoGastoId;
    private String motivoGastoNombre;
    private BigDecimal monto;
    private String descripcion;
    private Date fecha;
    
    public Gasto() {
    }
    
    public Gasto(int usuarioId, int motivoGastoId, BigDecimal monto, String descripcion, Date fecha) {
        this.usuarioId = usuarioId;
        this.motivoGastoId = motivoGastoId;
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
    
    public int getMotivoGastoId() {
        return motivoGastoId;
    }
    
    public void setMotivoGastoId(int motivoGastoId) {
        this.motivoGastoId = motivoGastoId;
    }
    
    public String getMotivoGastoNombre() {
        return motivoGastoNombre;
    }
    
    public void setMotivoGastoNombre(String motivoGastoNombre) {
        this.motivoGastoNombre = motivoGastoNombre;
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


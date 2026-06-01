package com.ms.gestion_hotelera.model.response;

public class SuccessResponse<T> {

    private Integer codigo;
    private String msj;
    private T info;

    public SuccessResponse() {
    }

    public SuccessResponse(Integer codigo, String msj, T info) {
        this.codigo = codigo;
        this.msj = msj;
        this.info = info;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getMsj() {
        return msj;
    }

    public void setMsj(String msj) {
        this.msj = msj;
    }

    public T getInfo() {
        return info;
    }

    public void setInfo(T info) {
        this.info = info;
    }
}

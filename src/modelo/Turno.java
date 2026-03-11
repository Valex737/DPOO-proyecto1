package modelo;

import java.util.ArrayList;

public class Turno {

    private String idTurno;
    private String diaSemana;
    private String idEmpleado;
    private ArrayList<RegistroTurnos> registros;

    public Turno(String idTurno, String diaSemana, String idEmpleado) {
        this.idTurno = idTurno;
        this.diaSemana = diaSemana;
        this.idEmpleado = idEmpleado;
        this.registros = new ArrayList<RegistroTurnos>();
    }

    public String getIdTurno() {
        return idTurno;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public ArrayList<RegistroTurnos> getRegistros() {
        return registros;
    }
}

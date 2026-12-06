package Pck_Control;

import Pck_Model.LucroModel;
import Pck_Persistencia.LucroPersistencia;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;

public class LucroControl {

    private final LucroPersistencia lucroPersistencia = new LucroPersistencia();

    public ArrayList<LucroModel> consultarLucroPorMes(int ano) throws SQLException {
        return lucroPersistencia.consultarLucroPorMes(ano);
    }

    public BigDecimal consultarLucroDoAno(int ano) throws SQLException {
        return lucroPersistencia.consultarLucroDoAno(ano);
    }
}

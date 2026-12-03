/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;

import co.edu.sena.exerciseagentea.model.Shed;
import co.edu.sena.exerciseagentea.model.Line;
import co.edu.sena.exerciseagentea.model.FatteningLot;
import co.edu.sena.exerciseagentea.view.utils.MessageUtils;
import java.awt.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * FECHA:25/11/2026
 *
 * @author H.Suarez Objetivo: clase para conexion a tabla fatteningLot
 */
public class DBFatteningLot extends DBConnection {

    public void insert(FatteningLot fatteningLot) {
        try {
            connect();
            String sql = "insert into fattening_lot values (null,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, fatteningLot.getLotCode());
            ps.setString(2, fatteningLot.getBirthdate());
            ps.setInt(3, fatteningLot.getDensity());
            ps.setInt(4, fatteningLot.getInitialNumber());
            ps.setInt(5, fatteningLot.getFinalNumber());
            ps.setDouble(6, fatteningLot.getInitialWeight());
            ps.setInt(7, fatteningLot.getLineId().getId());
            ps.setInt(8, fatteningLot.getShedId().getId());
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al insertar la usuario " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void update(FatteningLot fatteningLot) {
        try {
            connect();
            String sql = "update fattening_lot set lot_code = ?, birthdate = ? , density = ? , initial_number = ? , " + " final_number = ? , initial_weight line_id =?  where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            int position = 0;
            ps.setString(++position, fatteningLot.getLotCode());
            ps.setString(++position, fatteningLot.getBirthdate());
            ps.setInt(++position, fatteningLot.getInitialNumber());
            ps.setInt(++position, fatteningLot.getFinalNumber());
            ps.setDouble(++position, fatteningLot.getInitialWeight());
            ps.setInt(++position, fatteningLot.getLineId().getId());
            ps.setInt(++position, fatteningLot.getShedId().getId());

            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al modificar el lote de engorde " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public void delete(int id) {
        try {
            connect();
            String sql = "delete from fattening_lot where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al eliminar el lote de engorde " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public List<FatteningLot> findAll() {
        List<FatteningLot> result = new ArrayList<>();
        try {
            connect();
            String query = "select * from fattening_lot, line,shed" + " where fattening_lot.line_id = line.id and shed.id = shed_id ";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {

                //KF
                Line line = new Line(resultSet.getInt(10), resultSet.getString("line_Id"));
                Shed shed = new Shed(resultSet.getInt(12), resultSet.getString("shed_Id"));

                FatteningLot fatteningLot = new FatteningLot();
                fatteningLot.setId(resultSet.getInt("id"));
                fatteningLot.setLotCode(resultSet.getLong("lot_code"));
                fatteningLot.setBirdthdate(resultSet.getString("birthdate"));
                fatteningLot.setDensity(resultSet.getInt("density"));
                fatteningLot.setInitialNumber(resultSet.getString("initial_number"));
                fatteningLot.setFinalNumber(resultSet.getString("final_number"));
                fatteningLot.setLine(line);
                fatteningLot.setShed(shed);
                result.add(fatteningLot);
            }

            resultSet.close();

        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar los usuarios " + e.getMessage());
        } finally {
            disconnect();
        }

        return result;
    }

    public FatteningLot find(int id) {
        FatteningLot fatteningLot = null;
        try {
            connect();
            String query = "select * from fattening_lot line,shed" + "where  fatteningLot.line_id = line.id and fatteningLot.shed_id = shed.id";
            PreparedStatement ps = connection.prepareCall(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                //KF
                Line line = new Line(resultSet.getInt(10), resultSet.getString("line"));
                Shed shed = new Shed(resultSet.getInt(12), resultSet.getString("shed"));

                FatteningLot fatteningLot = new FatteningLot();
                fatteningLot.setId(resultSet.getInt("id"));
                fatteningLot.setLotCode(resultSet.getLong("lot_code"));
                fatteningLot.setBirdthdate(resultSet.getString("birthdate"));
                fatteningLot.setDensity(resultSet.getInt("density"));
                fatteningLot.setInitialNumber(resultSet.getString("initial_number"));
                fatteningLot.setFinalNumber(resultSet.getString("final_number"));
                fatteningLot.setLine(line);
                fatteningLot.setShed(shed);
                result.add(fatteningLot);
            }

            resultSet.close();
            ps.close();
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar las líneas " + e.getMessage());
        } finally {
            disconnect();
        }

        return fatteningLot;
    }

}

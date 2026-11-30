package unoeste.fipp.manedeliveryfx;

import javafx.application.Application;
import unoeste.fipp.manedeliveryfx.db.util.SingletonDB;

import javax.swing.*;

public class Launcher {
    public static void main(String[] args) {
        if(SingletonDB.conectar()){
            Application.launch(ManeDeliveryFX.class, args);
        }else{
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao PostgreSQL " + SingletonDB.getConexao().getMensagemErro());
        }

    }
}

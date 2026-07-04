package model;



import model.FacePlusPlusService;
import view.AplikasiBanjirView;
import controller.AplikasiBanjirController;

public class MainApp {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            AplikasiBanjirView view = new AplikasiBanjirView();
            FacePlusPlusService service = new FacePlusPlusService();
            
            new AplikasiBanjirController(view, service);
            
            view.setVisible(true);
        });
    }
}
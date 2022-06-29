/**
 * Sample Skeleton for 'Scene.fxml' Controller Class
 */

package it.polito.tdp.itunes;

import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;

import it.polito.tdp.itunes.model.Album;
import it.polito.tdp.itunes.model.AlbumBilancio;
import it.polito.tdp.itunes.model.Model;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class FXMLController {
	
	private Model model;

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="btnAdiacenze"
    private Button btnAdiacenze; // Value injected by FXMLLoader

    @FXML // fx:id="btnCreaGrafo"
    private Button btnCreaGrafo; // Value injected by FXMLLoader

    @FXML // fx:id="btnPercorso"
    private Button btnPercorso; // Value injected by FXMLLoader

    @FXML // fx:id="cmbA1"
    private ComboBox<Album> cmbA1; // Value injected by FXMLLoader

    @FXML // fx:id="cmbA2"
    private ComboBox<Album> cmbA2; // Value injected by FXMLLoader

    @FXML // fx:id="txtN"
    private TextField txtN; // Value injected by FXMLLoader

    @FXML // fx:id="txtResult"
    private TextArea txtResult; // Value injected by FXMLLoader

    @FXML // fx:id="txtX"
    private TextField txtX; // Value injected by FXMLLoader

    @FXML
    void doCalcolaAdiacenze(ActionEvent event) {
    	txtResult.clear();
    	Album a;
    	try {
    		a=cmbA1.getValue();
		} catch (Exception e) {
			txtResult.setText("Specificare un album\n");
			return;
		}
    	if(a==null) {
    		txtResult.setText("Specificare un album\n");
    		return;
    	}
    	List<AlbumBilancio> listaAlbumBilancio=new ArrayList<>(model.calcolaAdiacenze(a));
    	Collections.sort(listaAlbumBilancio);
    	for(AlbumBilancio ab:listaAlbumBilancio) {
    		txtResult.appendText(ab.toString()+"\n");
    	}
    }

    @FXML
    void doCalcolaPercorso(ActionEvent event) {
    	txtResult.clear();
    	double x=-1;
    	try {
			x=Double.parseDouble(txtX.getText());
		} catch (Exception e) {
			txtResult.setText("Inserire un valore della soglia\n");
			return;
		}
    	if(x<=0.0) {
    		txtResult.setText("Inserire un peso maggiore di zero\n");
    		return;
    	}
    	Album a1;
    	try {
    		a1=cmbA1.getValue();
		} catch (Exception e) {
			txtResult.setText("Specificare primo album\n");
			return;
		}
    	if(a1==null) {
    		txtResult.setText("Specificare primo album\n");
    		return;
    	}
    	Album a2;
    	try {
    		a2=cmbA2.getValue();
		} catch (Exception e) {
			txtResult.setText("Specificare secondo album\n");
			return;
		}
    	if(a2==null) {
    		txtResult.setText("Specificare secondo album\n");
    		return;
    	}
    	List<Album> percorso=new ArrayList<>(model.calcolaPercorso(a1, a2, x));
    	for(Album a:percorso) {
    		txtResult.appendText(a+"\n");
    	}
    }

    @FXML
    void doCreaGrafo(ActionEvent event) {
    	txtResult.clear();
    	double n=-1;
    	try {
			n=Double.parseDouble(txtN.getText());
		} catch (Exception e) {
			txtResult.setText("Inserire un valore di N\n");
			return;
		}
    	if(n<=0.0) {
    		txtResult.setText("Inserire un valore maggiore di zero\n");
    		return;
    	}
    	model.creaGrafo(n);
    	
    	txtResult.appendText("Grafo creato!\n");
    	txtResult.appendText("# Vertici : " + this.model.nVertici() + "\n");
    	txtResult.appendText("# Archi : " + this.model.nArchi() + "\n");
    	
    	List<Album> listaVertici=new ArrayList<>(model.listaVertici());
    	Collections.sort(listaVertici);
    	cmbA1.getItems().clear();
    	for(Album a:listaVertici)
    		cmbA1.getItems().add(a);
    	cmbA2.getItems().clear();
    	for(Album a2:listaVertici)
    		cmbA2.getItems().add(a2);
    }

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        assert btnAdiacenze != null : "fx:id=\"btnAdiacenze\" was not injected: check your FXML file 'Scene.fxml'.";
        assert btnCreaGrafo != null : "fx:id=\"btnCreaGrafo\" was not injected: check your FXML file 'Scene.fxml'.";
        assert btnPercorso != null : "fx:id=\"btnPercorso\" was not injected: check your FXML file 'Scene.fxml'.";
        assert cmbA1 != null : "fx:id=\"cmbA1\" was not injected: check your FXML file 'Scene.fxml'.";
        assert cmbA2 != null : "fx:id=\"cmbA2\" was not injected: check your FXML file 'Scene.fxml'.";
        assert txtN != null : "fx:id=\"txtN\" was not injected: check your FXML file 'Scene.fxml'.";
        assert txtResult != null : "fx:id=\"txtResult\" was not injected: check your FXML file 'Scene.fxml'.";
        assert txtX != null : "fx:id=\"txtX\" was not injected: check your FXML file 'Scene.fxml'.";

    }

    
    public void setModel(Model model) {
    	this.model = model;
    }
}

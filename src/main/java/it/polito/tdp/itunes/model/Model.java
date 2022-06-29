package it.polito.tdp.itunes.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jgrapht.Graph;
import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleWeightedGraph;

import it.polito.tdp.itunes.db.ItunesDAO;

public class Model {
	
	ItunesDAO dao;
	Graph<Album,DefaultWeightedEdge> grafo;
	Map<Integer, Album> idAlbumMap;
	List<Album> percorso;
	int NMax;
	
	public Model() {
		dao=new ItunesDAO();
		idAlbumMap=new HashMap<>();
		for(Album a:dao.getAllAlbums()) {
			idAlbumMap.put(a.getAlbumId(), a);
		}
	}

	public void creaGrafo(double n) {
		grafo=new SimpleWeightedGraph<>(DefaultWeightedEdge.class);
		List<Album> listaAlbum=new ArrayList<>(dao.getAlbumMaggioriN(n));
		Graphs.addAllVertices(this.grafo, listaAlbum);
		
		for(Album a1:this.grafo.vertexSet()) {
			for(Album a2:this.grafo.vertexSet()) {
				double peso=dao.getPeso(a1.getAlbumId(),a2.getAlbumId());
				if(peso>0) {
					Graphs.addEdge(this.grafo, a1, a2, peso);
				}
			}
		}
	}
	
	public List<AlbumBilancio> calcolaAdiacenze(Album a) {
		List<AlbumBilancio> risultato=new ArrayList<>();
		for(Album alb:Graphs.neighborListOf(this.grafo, a)) {
			double somma=0;
			for(DefaultWeightedEdge e:this.grafo.edgesOf(alb)) {
				somma+=this.grafo.getEdgeWeight(e);
			}
			Double media=somma/(Graphs.neighborListOf(this.grafo, alb).size());
			AlbumBilancio albumBil=new AlbumBilancio(alb, media);
			risultato.add(albumBil);
		}
		
		return risultato;
	}
	
	public List<Album> calcolaPercorso(Album a1, Album a2, double x) {
		percorso=new ArrayList<>();
		NMax=-1;
		List<AlbumBilancio> listaAlbumBilancio=new ArrayList<>();
		for(Album a:this.grafo.vertexSet()) {
			double somma=0;
			for(DefaultWeightedEdge e:this.grafo.edgesOf(a)) {
				somma+=this.grafo.getEdgeWeight(e);				}
			Double media=somma/(Graphs.neighborListOf(this.grafo, a).size());
			AlbumBilancio albumBil=new AlbumBilancio(a, media);
			listaAlbumBilancio.add(albumBil);
		}
		List<Album> candidati=new ArrayList<>();
		for(AlbumBilancio ab:listaAlbumBilancio) {
			if(ab.getBilancio()>x) {
				candidati.add(ab.getAlbum());
			}
		}
		List<Album> parziale=new ArrayList<>();
		parziale.add(a1);
		ricorsione(parziale,candidati,a2);
		
		return percorso;
	}	
	
	
	
	private void ricorsione(List<Album> parziale, List<Album> candidati, Album a2) {
		if(candidati.size()==0) {   //condizione terminazione
			return;
		}
		for(Album a:candidati) {
			if(!parziale.contains(a)) {
				parziale.add(a);
				if(a.equals(a2)){
					if(parziale.size()>NMax) {
						percorso=new ArrayList<>(parziale);
					}
				}
				ricorsione(parziale, candidati, a2);
				parziale.remove(parziale.size()-1);
			}
		}
		
	}

	public int nVertici() {
		return this.grafo.vertexSet().size();
	}
	
	public int nArchi() {
		return this.grafo.edgeSet().size();
	}

	public List<Album> listaVertici() {
		List<Album> listaVertici=new ArrayList<Album>(this.grafo.vertexSet());
		Collections.sort(listaVertici);
		return listaVertici;
	}

	
}

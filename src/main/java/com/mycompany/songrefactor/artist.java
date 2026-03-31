/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.songrefactor;

/**
 *
 * @author rakad
 */
public class artist {
    private String artistName;
    private String artistAlias;
    private String artistImageURL;

    public artist(String artistName, String artistAlias, String artistImageURL) {
        this.artistName = artistName;
        this.artistAlias = artistAlias;
        this.artistImageURL = artistImageURL;
    }
    
    public void printInfo(){
        if(artistName != null && !artistName.isEmpty()){
            System.out.println("Artist Name: " + artistName);
        }
        
        if(artistAlias != null && !artistAlias.isEmpty()){
            System.out.println("Artist Alias: " + artistAlias);
        }
    }
}

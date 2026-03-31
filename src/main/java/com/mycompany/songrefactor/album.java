/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.songrefactor;

/**
 *
 * @author rakad
 */
public class album {
    private String albumName;
    private String albumCoverURL;

    public album(String albumName, String albumCoverURL) {
        this.albumName = albumName;
        this.albumCoverURL = albumCoverURL;
    }
    
    public void printInfo(){
        if(albumName != null && !albumName.isEmpty()){
            System.out.println("Album Name: " + albumName);
        }
    }
}

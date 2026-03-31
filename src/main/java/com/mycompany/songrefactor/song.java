/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.songrefactor;

/**
 *
 * @author rakad
 */
public class song {
    private String id;
    private String title;
    private String releaseYear;
    private String musicFileURL;
    private genre Genre = genre.UNDEFINED;
    
    private album Album;
    private artist Artist;

    public song(String id, String title, String releaseYear, String musicFileURL) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.musicFileURL = musicFileURL;
    }

    public void setAlbum(album Album) {
        this.Album = Album;
    }

    public void setArtist(artist Artist) {
        this.Artist = Artist;
    }

    public void setGenre(genre Genre) {
        this.Genre = Genre;
    }
    
    public void printInfo(detail detailLevel){
        System.out.println("Song Title: " + title);
        System.out.println("Release Year: " + releaseYear);
        if(Genre != genre.UNDEFINED){
            System.out.println("Genre: " +  Genre.name());
        }
        
        switch(detailLevel){
            case SONG_AND_ARTIST:
                printArtistData();
                break;
            case SONG_AND_ALBUM:
                printAlbumData();
                break;
            case FULLSONG:
                printArtistData();
                printAlbumData();
                break;
            default:
                break;
        }
    }
    
    private void printArtistData(){
        if(Artist != null){
            Artist.printInfo();
        }
    }
    
    private void printAlbumData(){
        if(Album != null){
            Album.printInfo();
        }
    }
}

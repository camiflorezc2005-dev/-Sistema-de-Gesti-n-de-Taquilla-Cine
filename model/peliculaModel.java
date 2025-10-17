package model;

public class peliculaModel {
    private int movieId;
    private String movieTitle;
    private String movieGenre;
    private String movieStatus;

    public peliculaModel(String movieTitle, String movieGenre, String movieStatus) {
        this.movieTitle = movieTitle;
        this.movieGenre = movieGenre;
        this.movieStatus = movieStatus;
    }

    public peliculaModel() {}

    public int getMovieId() { 
        return movieId; 
    }

    public void setMovieId(int movieId) { 
        this.movieId = movieId; 
    }

    public String getMovieTitle() { 
        return movieTitle; 
    }

    public void setMovieTitle(String movieTitle) { 
        this.movieTitle = movieTitle; 
    }

    public String getMovieGenre() { 
        return movieGenre; 
    }

    public void setMovieGenre(String movieGenre) { 
        this.movieGenre = movieGenre; 
    }

    public String getMovieStatus() { 
        return movieStatus; 
    }

    public void setMovieStatus(String movieStatus) { 
        this.movieStatus = movieStatus; 
    }

}


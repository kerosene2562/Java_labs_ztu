package movie_api.demo.exception;

public class InvalidMovieYear extends RuntimeException {
    public InvalidMovieYear(String message)
    {
        super(message);
    }
}

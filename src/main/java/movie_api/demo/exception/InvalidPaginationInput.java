package movie_api.demo.exception;

public class InvalidPaginationInput extends RuntimeException {
    public InvalidPaginationInput(String message)
    {
        super(message);
    }
}

package movie_api.demo.exception;

public class ResourceIsRelated extends RuntimeException {
    public ResourceIsRelated(String message)
    {
        super(message);
    }
}

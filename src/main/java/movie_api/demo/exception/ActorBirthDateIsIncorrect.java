package movie_api.demo.exception;

public class ActorBirthDateIsIncorrect extends RuntimeException {
    public ActorBirthDateIsIncorrect(String message)
    {
        super(message);
    }
}

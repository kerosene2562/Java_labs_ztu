package movie_api.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import movie_api.demo.dto.ApiError;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(RuntimeException.class)
    public ApiError handleRuntimeException(RuntimeException e)
    {
        return new ApiError(e.getMessage(), HttpStatus.BAD_REQUEST.value());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ApiError handleBadRequest(HttpMessageNotReadableException e)
    {
        return new ApiError("invalid date birth", 400);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ActorBirthDateIsIncorrect.class)
    public ApiError handleInvalidBirthDate(ActorBirthDateIsIncorrect e)
    {
        return new ApiError(e.getMessage(), HttpStatus.BAD_REQUEST.value());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ApiError handleResourceNotFound(ResourceNotFoundException e)
    {
        return new ApiError(e.getMessage(), HttpStatus.NOT_FOUND.value());
    }
    
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ResourceIsRelated.class)
    public ApiError handleResourceIsRelated(ResourceIsRelated e)
    {
        return new ApiError(e.getMessage(), HttpStatus.BAD_REQUEST.value());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(InvalidPaginationInput.class)
    public ApiError handeInvalidPagination(InvalidPaginationInput e)
    {
        return new ApiError(e.getMessage(), HttpStatus.BAD_REQUEST.value());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(InvalidMovieYear.class)
    public ApiError handleInvalidMovieYear(InvalidMovieYear e)
    {
        return new ApiError(e.getMessage(), HttpStatus.BAD_REQUEST.value());
    }
}

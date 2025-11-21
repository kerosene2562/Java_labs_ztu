package movie_api.demo.dto;

import java.time.LocalDateTime;

public class ApiError {
    private String error;
    private int status;
    private LocalDateTime dateTime;

    public ApiError(String error, int status)
    {
        this.error = error;
        this.status = status;
        this.dateTime = LocalDateTime.now();
    }

    public String getError()
    {
        return this.error;
    }

    public int getStatus()
    {
        return this.status;
    }

    public LocalDateTime getDateTime()
    {
        return this.dateTime;
    }
}

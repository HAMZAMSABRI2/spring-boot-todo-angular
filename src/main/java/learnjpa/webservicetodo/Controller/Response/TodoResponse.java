package learnjpa.webservicetodo.Controller.Response;

public class TodoResponse {

    public TodoResponse()
    {

    }
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public TodoResponse(String message) {
        this.message = message;
    }
}

public class writingException extends Exception {
    @Override
    public String getMessage() {
        return "you didn't provide text to write";
    }
}

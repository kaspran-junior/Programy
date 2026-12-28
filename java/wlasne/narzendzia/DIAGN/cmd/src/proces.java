import java.io.IOException;

public class proces {
    static void main(String[] args) throws IOException {
        Process process = new ProcessBuilder("cmd")
                .redirectErrorStream(true)
                .start();


        terminalClient cmd = new terminalClient();

        cmd.connect();

        if(cmd.isConnected()){

        }
    }
}

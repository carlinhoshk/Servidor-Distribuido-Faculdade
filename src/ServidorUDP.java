import java.net.*;

public class ServidorUDP {
    public static void main(String[] args) {
        int port = 12345;

        try (DatagramSocket socket = new DatagramSocket(port)) {
            byte[] buffer = new byte[1024];
            System.out.println("Servidor UDP aguardando mensagens na porta " + port);

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String mensagem = new String(packet.getData(), 0, packet.getLength());
                InetAddress address = packet.getAddress();
                int clientPort = packet.getPort();

                System.out.println("Mensagem recebida: " + mensagem);

                if (mensagem.equalsIgnoreCase("sair")) {
                    System.out.println("Cliente solicitou encerramento. Fechando servidor...");
                    break;
                }

                String resposta = "Mensagem recebida com sucesso!";
                byte[] respostaBytes = resposta.getBytes();

                DatagramPacket respostaPacket =
                        new DatagramPacket(respostaBytes, respostaBytes.length, address, clientPort);
                socket.send(respostaPacket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

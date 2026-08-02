package swing.puissance4.Network;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

public class NetworkHelper {
    public static List<String> getIpAddress(){
        List<String> ipAddressList = new ArrayList<>();
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface networkInterface = interfaces.nextElement();
                Enumeration<InetAddress> addresses = networkInterface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress address = addresses.nextElement();
                    // On filtre pour ne garder que les adresses IPv4 (et pas localhost)
                    if (!address.isLoopbackAddress() && address.getAddress().length == 4) {
                        System.out.println("Adresse IP locale : " + address.getHostAddress());
                        ipAddressList.add(address.getHostAddress());
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }
        return ipAddressList;
    }
}
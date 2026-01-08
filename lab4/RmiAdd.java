import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;

// Interface that defines the remote method
interface Adder extends Remote {
    int add(int x, int y) throws RemoteException;
}

// Implementation of the remote interface
class AdderImpl extends UnicastRemoteObject implements Adder {
    AdderImpl() throws RemoteException {
        super();
    }

    public int add(int x, int y) {
        return x + y;
    }
}

// Main class to start the RMI server and client
public class RmiAdd {
    public static void main(String[] args) {
        try {
            // Start the RMI registry
            LocateRegistry.createRegistry(1099);

            // Create an instance of the AdderImpl class
            AdderImpl adder = new AdderImpl();

            // Bind the remote object's stub in the registry
            Naming.rebind("Adder", adder);

            System.out.println("Server is ready...");

            // Client code to look up the remote object and invoke the add method
            Adder stub = (Adder) Naming.lookup("rmi://localhost/Adder");
            int result = stub.add(20, 25);

            System.out.println("Result of 20 + 25: " + result);
        } catch (Exception e) {
            System.out.println("Exception: " + e);
        }
    }
}

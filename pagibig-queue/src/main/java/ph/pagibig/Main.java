package ph.pagibig;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        HelpDeskStation s1 = new HelpDeskStation("A");
        HelpDeskStation s2 = new HelpDeskStation("B");
        HelpDeskStation s3 = new HelpDeskStation("C");
        OnlineMonitor monitor = new OnlineMonitor(); monitor.start();
        ExecutorService exec = Executors.newFixedThreadPool(3);
        System.out.println("Pag-ibig Centralized Queue Demo");
        System.out.println("Commands: call A|B|C | reset A|B|C n | show | exit");
        Scanner sc = new Scanner(System.in);
        QueueManager qm = QueueManager.getInstance();
        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] p = line.split("\\s+");
            String cmd = p[0].toLowerCase();
            try {
                switch (cmd) {
                    case "call" -> {
                        if (p.length<2) {System.out.println("Usage: call A|B|C"); break;}
                        String id=p[1].toUpperCase();
                        HelpDeskStation st=switch(id){case"A"->s1;case"B"->s2;case"C"->s3;default->null;};
                        if(st==null)System.out.println("Unknown station");
                        else exec.submit(st::callNext);
                    }
                    case "reset" -> {
                        if (p.length<3){System.out.println("Usage: reset A|B|C n");break;}
                        String id=p[1].toUpperCase();
                        int n=Integer.parseInt(p[2]);
                        HelpDeskStation st=switch(id){case"A"->s1;case"B"->s2;case"C"->s3;default->null;};
                        if(st!=null)st.resetQueue(n); else System.out.println("Unknown station");
                    }
                    case "show" -> System.out.println("Central queue number: "+qm.getCurrentNumber());
                    case "exit" -> {
                        monitor.stop(); exec.shutdownNow(); sc.close(); System.out.println("Bye!"); return;
                    }
                    default -> System.out.println("Unknown command.");
                }
            } catch(Exception e){System.out.println("Error: "+e.getMessage());}
        }
    }
}

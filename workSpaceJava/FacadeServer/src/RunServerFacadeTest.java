import org.w3c.dom.ls.LSOutput;

public class RunServerFacadeTest {
    public static void main(String[] args) {
        ScheduleServer scheduleServer = new ScheduleServer();
        ScheduleServerFacade facadeServer = new ScheduleServerFacade(scheduleServer);// TODO fachada new

        System.out.println("Start working ... ");
        System.out.println("After work done ...");
        facadeServer.stopServer();
    }
}

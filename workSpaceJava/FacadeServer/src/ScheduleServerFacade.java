public class ScheduleServerFacade {
    //facade contiene todas las subclases
    private ScheduleServer scheduleServer;

    public ScheduleServerFacade(ScheduleServer scheduleServer) {
        this.scheduleServer = scheduleServer;
    }
    public void startServer(){
        scheduleServer.startBooting();
        scheduleServer
    }
    public void stopServer(){

    }
}

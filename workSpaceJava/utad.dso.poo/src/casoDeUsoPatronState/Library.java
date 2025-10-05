package casoDeUsoPatronState;

//esta clase representa la biblioteca base
public class Library {

	private PullPushModelObservable notificationManager;


    public Library() {
        this.notificationManager = null;
    }

    public Library(PullPushModelObservable notificationManager) {
        this.notificationManager = notificationManager;
    }

    public void setGestor(PullPushModelObservable notificationManager) {
        this.notificationManager = notificationManager;
    }

    public PullPushModelObservable getGestor() {
        return notificationManager;
    }
}
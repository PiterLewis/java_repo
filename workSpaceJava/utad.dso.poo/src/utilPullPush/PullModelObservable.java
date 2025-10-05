package utilPullPush;

public class PullModelObservable {
	
	public PullPushModelObserver(String name) {
		super(name);
	}
	
	public void update(Observable observable, Object object) {
		if(observable instanceof PullPushModelObservable) {
			System.out.println(this.name + "observes in model" + (PullPushModelObservable));
		}
	}
}

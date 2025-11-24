package Behavioral.State.Remote;

public class OffState implements IRemoteState {
    @Override
    public void handle(RemoteControl remote) {
        System.out.println("TV OFF -> ON");
        remote.setState(new OnState());
    }
}

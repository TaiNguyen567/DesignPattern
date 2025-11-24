package Behavioral.State.Remote;

public class OnState implements IRemoteState {
    @Override
    public void handle(RemoteControl remote) {
        System.out.println("TV OFF -> ON");
        remote.setState(new OffState());
    }
}

public class Message {
    private int id;
    private String content;
    private User sender;
    private User receiver;
    private boolean broadcast;

    public Message(int id, String content, User sender, User receiver,boolean broadcast) {
        this.id = id;
        this.content = content;
        this.sender = sender;
        this.receiver = receiver;
        this.broadcast=broadcast ;
    }

    public int getId() {
        return id;
    }

    public User getReceiver() {
        return receiver;
    }

    @Override
    public String toString() {
        return "Message "+ id +"\nFrom: "+ sender.name() +"\nTo:" +receiver.name()+"\nContent: "+content;
    }
}

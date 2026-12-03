public class UserIterator {
    private int next;
    private User[] users;

    public UserIterator(User[] users){
        this.users = users;
        next = users.length-1;
    }

    public boolean hasNext(){
        return next >= 0;
    }

    public User next(){
        User temp = users[next];
        next--;
        return temp;
    }
}

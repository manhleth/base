public class client {
    private SMSService emailservice = new SMSService();
    public void SendMessage(String message){
        emailservice.SendMessage(message);
    }

}

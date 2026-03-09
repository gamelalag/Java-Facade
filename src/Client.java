public class Client {
    public void share(String message){
        SocailMediaFacade socailMediaFacade = new SocailMediaFacade(new Twitter(),new Facebook(),new LinkedIn());
        socailMediaFacade.share(message);
    }
}

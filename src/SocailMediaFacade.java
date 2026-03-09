public class SocailMediaFacade {
    private Facebook fb;
    private LinkedIn linkedIn;
    private  Twitter twitter;
    public SocailMediaFacade(Twitter twitter, Facebook fb, LinkedIn linkedIn) {
        this.fb = fb;
        this.linkedIn = linkedIn;
        this.twitter = twitter;
    }
    public void share(String message){
        this.twitter.setMessage(message);
        this.fb.setMessage(message);
        this.linkedIn.setMessage(message);
        this.twitter.share();
        this.fb.share();
        this.linkedIn.share();
    }
}

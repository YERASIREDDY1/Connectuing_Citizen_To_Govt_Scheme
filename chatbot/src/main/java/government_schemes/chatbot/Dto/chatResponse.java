package government_schemes.chatbot.Dto;

public class chatResponse {

	private String reply;
	private boolean fromdb;
	public chatResponse(String reply, boolean fromdb) {
		super();
		this.reply = reply;
		this.fromdb = fromdb;
	}
	public String getReply() {
		return reply;
	}
	public void setReply(String reply) {
		this.reply = reply;
	}
	public boolean isFromdb() {
		return fromdb;
	}
	public void setFromdb(boolean fromdb) {
		this.fromdb = fromdb;
	}
	
}

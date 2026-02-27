package braindatawire.collegemanagement.model;

public class Student {

	private int Sid;
	private String Sname;
	private Batch batch;

	public void setSid(int Sid) {
		this.Sid = Sid;
	}

	public int getSid() {
		return Sid;
	}

	public void setSname(String Sname) {
		this.Sname = Sname;
	}

	public String getSname() {
		return Sname;
	}

	public void setBatch(Batch batch) {
		this.batch = batch;
	}

	public Batch getbatch() {
		return batch;
	}

}

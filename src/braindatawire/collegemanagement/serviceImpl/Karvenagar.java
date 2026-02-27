package braindatawire.collegemanagement.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import braindatawire.collegemanagement.model.Batch;
import braindatawire.collegemanagement.model.Course;
import braindatawire.collegemanagement.model.Faculty;
import braindatawire.collegemanagement.model.Student;
import braindatawire.collegemanagement.service.Cjc;

public class Karvenagar implements Cjc {
	Scanner sc = new Scanner(System.in);

	List<Course> clist = new ArrayList<>();
	List<Faculty> flist = new ArrayList<>();
	List<Batch> blist = new ArrayList<>();
	List<Student> Slist = new ArrayList<>();

	@Override
	public void addCourse() {
		Course c = new Course();
		System.out.println("enter cid here");
		c.setCid(sc.nextInt());
		System.out.println("enter cname here");
		c.setCname(sc.next() + sc.nextLine());
		clist.add(c);
	}

	@Override
	public void viweCoures() {

		for (Course course : clist) {
			System.out.println("Course Id :" + course.getCid());
			System.out.println("Course Name :" + course.getCname());
		}

	}

	@Override
	public void addFaculty() {

		Faculty f = new Faculty();
		System.out.println("enter Fid here");
		f.setFid(sc.nextInt());
		System.out.println("enter FName here");
		f.setFname(sc.next()+sc.nextLine());

		System.out.println("Enter Course Id");
		int cid = sc.nextInt();

		for (Course course : clist) {

			if (cid == course.getCid()) {
				f.setCourse(course);
			}

		}

		flist.add(f);

	}

	@Override
	public void viewFaculty() {

		for (Faculty faculty : flist) {
			System.out.println("Faculty id :" + faculty.getFid());
			System.out.println("Faculty Name :" + faculty.getFname());
			System.out.println("Course ID :" + faculty.getCourese().getCid());
			System.out.println("Course Name :" + faculty.getCourese().getCname());
		}

	}

	@Override
	public void addBatch() {
		Batch b = new Batch();
		System.out.println("enter Bid here");
		b.setBid(sc.nextInt());
		System.out.println("enter BName here");
		b.setBname(sc.nextLine());

		System.out.println("Enter ");

	}

	@Override
	public void viewBatch() {
		for (Batch batch : blist) {
			System.out.println("Batch id :" + batch.getBid());
			System.out.println("Batch Name :" + batch.getBname());
			System.out.println("Faculty ID :" + batch.getFaculty().getFid());
			System.out.println("Faculty Name :" + batch.getFaculty().getFid());

		}

	}

	@Override
	public void addStudent() {
		Student s = new Student();
		System.out.println("enter Sid here");
		s.setSid(sc.nextInt());
		System.out.println("enter SName here");
		s.setSname(sc.nextLine());

		System.out.println("Enter ");

	}

	@Override
	public void viewStudent() {
		for (Student student : Slist) {
			System.out.println("Student id :" + student.getSid());
			System.out.println("Student Name :" + student.getSname());
			System.out.println("Btach ID :" + student.getbatch().getBid());
			System.out.println("Batch Name :" + student.getbatch().getBid());

		}
	}

}
package braindatawire.collegemanagement.clint;


	import java.util.*;

	import braindatawire.collegemanagement.serviceImpl.Karvenagar;

	public class test {
		public static void main(String[] args) {
			Karvenagar k = new Karvenagar();
			Scanner sc = new Scanner(System.in);

			while (true) {
				System.out.println("Enter 1 For Add Course");
				System.out.println("Enter 2 For View Course");
				System.out.println("Enter 3 For Add Faculty");
				System.out.println("Enter 4 For View Faculty");
				System.out.println("Enter 5 For Add Batch");
				System.out.println("Enter 6 For View Batch");
				System.out.println("Enter 7 For Add Student");
				System.out.println("Enter 8 For View Student");
				System.out.println("Enter 9 For Exit");

				System.out.println("Enter your choice:");
				int choice = sc.nextInt();

				switch (choice) {

				case 1:
					k.addCourse();
					break;

				case 2:
					k.viweCoures();
					break;

				case 3:
					k.addFaculty();

					break;

				case 4:
					k.viewFaculty();
					break;

				case 5:
					k.addBatch();
					break;

				case 6:
					k.viewBatch();
					break;

				case 7:
					k.addStudent();

					break;

				case 8:
					k.viewStudent();
					break;

				case 9:
					System.exit(0);
					break;

				default:
					System.out.println("Invalid choice");
					break;
				}
			}

		}
	}


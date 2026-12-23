package lambdademo;

public class Main {

	public static  void execute(Worker worker) {
		worker.doWork();
	}
	
	public static void main(String[] args) {
		execute(new Worker() {
			@Override
			public void doWork() {
				System.out.println("Doing work in anonymous class");
			}
		});
		
		// new way of doing the same thing using lambda expression
		execute(() -> System.out.println("Doing work in lambda expression"));
		
	}
}

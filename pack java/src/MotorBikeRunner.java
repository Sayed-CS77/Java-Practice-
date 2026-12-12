
public class MotorBikeRunner {

	public static void main(String[] args) {

		MotorBike ducati = new MotorBike();
		MotorBike honda = new MotorBike();

		ducati.start();
		honda.start();

		ducati.setSpeed(100);

		ducati.increaseSpeed(100);
		honda.increaseSpeed(60);

		ducati.decreaseSpeed(34);
		honda.decreaseSpeed(32);

		int ducatiSpeed = ducati.getSpeed();
		ducatiSpeed = ducatiSpeed + 100;
		ducati.setSpeed(ducatiSpeed);

		int hondaSpeed = honda.getSpeed();
		hondaSpeed = hondaSpeed + 100;
		honda.setSpeed(hondaSpeed);

		System.out.println(ducati.getSpeed());
		System.out.println(honda.getSpeed());

	}

}


public class SmartDevice
	{
		private String name;
		private int batteryLife;
		private boolean powerSaveMode;

		public SmartDevice(String name, int batteryLife, boolean powerSaveMode)
			{
				this.name = name;
				this.batteryLife = batteryLife;
				this.powerSaveMode = powerSaveMode;
			}

		public SmartDevice(String name, int batteryLife)
			{
				this.name = name;
				this.batteryLife = batteryLife;
				powerSaveMode = false;
			}

		public SmartDevice(String name)
			{
				this.name = name;
				batteryLife = 100;
				powerSaveMode = false;
			}

		public static int check()
			{
				SmartDevice d1 = new SmartDevice("Toaster");
				SmartDevice d2 = new SmartDevice("Phone", 45);
				SmartDevice d3 = new SmartDevice("Laptop", 60, true);

				return d2.batteryLife + d3.batteryLife + d1.batteryLife;
			}

		public static void runProblem2()
			{
				System.out.println(check());
			}
	}

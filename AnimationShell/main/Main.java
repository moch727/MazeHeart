public class Main {
	
	public static void main(String[] args)
	{
		ShellAnimation animation = new ShellAnimation();
		MapAnimationFrame frame = new MapAnimationFrame((Animation)animation);
		frame.start();
	}

}

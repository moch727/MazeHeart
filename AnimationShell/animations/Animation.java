
public interface Animation {
	
	public Universe getCurrentUniverse();
	
	public Universe switchUniverse(String event);
		
	public boolean getUniverseSwitched();

	public void acknowledgeUniverseSwitched();

	public boolean isComplete();

	public void setComplete(boolean complete);
	
	public void update(MapAnimationFrame frame, long actual_delta_time);	
	
}

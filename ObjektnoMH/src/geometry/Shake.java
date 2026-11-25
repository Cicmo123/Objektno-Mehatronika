package geometry;

public abstract class Shake implements Moveable, Comparable<Shake>{
	
	protected boolean selected;
	
	public Shake() {
		
	}
	
	public Shake(boolean selected) {
		this.selected= selected;
	}
	
	public abstract boolean contains(int x, int y);

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	

}

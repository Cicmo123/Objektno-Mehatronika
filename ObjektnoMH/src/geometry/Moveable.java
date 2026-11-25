package geometry;

public interface Moveable {
	
	//interfejsi dozvoljavaju samo staticke konstante
//	public static final boolean VALID = true;
	
	//interfejsi mogu imati samo apstraktne metode
//	public abstract void primer(); 
		
		//obzirom da se ocekuje da su metode javne i apstraktne, public i abstruct, kljucne reci se mogu izostaviti
	void moveTo(int x, int y);
	
	void moveBy(int byX, int byY);
	
	
}

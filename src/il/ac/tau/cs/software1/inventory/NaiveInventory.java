package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100 ;
	private Collectible[] collectibles_array ;
	private int items ;

	public NaiveInventory() {
		collectibles_array = new Collectible[INITIAL_CAPACITY] ;
		items = 0 ;
	}

	@Override
	public void collect(Collectible collectible) {
		if (items == collectibles_array.length) {
			Collectible[] new_array = new Collectible[items * 2] ;
			for (int i = 0 ; i < items ; i++) {new_array[i] = collectibles_array[i] ;}
			collectibles_array = new_array ;
		} 

		collectibles_array[items] = collectible ;
		items += 1 ;
	}

	@Override
	public float getTotalWeight() {
		float sum = 0.f ;
		for (int i = 0; i < items; i++) {sum += collectibles_array[i].getWeight() ;}		
		return sum;
	}

	@Override
	public int getCurrentCount() {
		return items ;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles_array ;
	}
}

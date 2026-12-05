package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collected_items; // - an array of Collectibles (it may be larger than the number of items actually stored)
	private int current_count; // - an int that counts how many items are actually stored
	
	public NaiveInventory() {
		this.collected_items = new Collectible[INITIAL_CAPACITY];
		this.current_count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (current_count == collected_items.length) {
			// Handle the case when the array is full 
			Collectible[] newArray = new Collectible[collected_items.length * 2];
			System.arraycopy(collected_items, 0, newArray, 0, collected_items.length);
			collected_items = newArray;
		} 
	    collected_items[current_count] = collectible;
	    current_count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i < current_count; i++) {
			totalWeight += collected_items[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return current_count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collected_items;
	}
}

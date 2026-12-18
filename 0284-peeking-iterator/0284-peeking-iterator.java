// Java Iterator interface reference:
// https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html

class PeekingIterator implements Iterator<Integer> {
    private final Iterator<Integer> it;
    private Integer nextElement;

	public PeekingIterator(Iterator<Integer> iterator) {
	    // initialize any member here.
        this.it = iterator;
        this.nextElement = it.hasNext()?it.next():null;
	}
	
    // Returns the next element in the iteration without advancing the iterator.
	public Integer peek() {
        return nextElement;
	}
	
	// hasNext() and next() should behave the same as in the Iterator interface.
	// Override them if needed.
	@Override
	public Integer next() {
        int current = nextElement;
        nextElement = it.hasNext() ? it.next() : null ;
        return current;
	}
	
	@Override
	public boolean hasNext() {
	    return nextElement!=null;
	}
}
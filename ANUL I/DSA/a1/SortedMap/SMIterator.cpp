#include "SMIterator.h"
#include "SortedMap.h"
#include <exception>

using namespace std;

SMIterator::SMIterator(const SortedMap& m) : map(m){
	this->currentPosition = 0;
}

//BC = WC = TC = T(1)
void SMIterator::first(){
	this->currentPosition = 0;
}

//BC = WC = TC = T(1)
void SMIterator::next(){
	if (!this->valid()) {
		throw exception("Iterator is not valid");
	}
	this->currentPosition++;
}

//BC = WC = TC = T(1)
bool SMIterator::valid() const{
	return this->currentPosition < this->map.mapSize;
}

//BC = WC = TC = T(1)
TElem SMIterator::getCurrent() const{
	if (!this->valid()) {
		throw exception("Iterator is not valid");
	}
	return this->map.elements[this->currentPosition];
}

//BC = WC = TC = T(1)
void SMIterator::jumpBackward(int k)
{
	if (!this->valid() || k <= 0 || this->map.mapSize < k) {
		throw exception("Can't perform this operation");
	}
	this->currentPosition -= k;
}



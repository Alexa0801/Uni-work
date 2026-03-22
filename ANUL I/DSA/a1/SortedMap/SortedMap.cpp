#include "SMIterator.h"
#include "SortedMap.h"
#include <exception>
using namespace std;

SortedMap::SortedMap(Relation r) {
    this->relation = r;
    this->mapSize = 0;
    this->elements = nullptr; 
}

//BC: T(1), when the key already exists in the first position, the value is updated
//WC: T(n)
//TC: O(n) !!!! 
TValue SortedMap::add(TKey k, TValue v) {
    for (int i = 0; i < this->mapSize; i++) {
        if (this->elements[i].first == k) {
            TValue oldValue = this->elements[i].second;
            this->elements[i].second = v;
            return oldValue;
        }
    }

    this->resize();

    int pos = this->mapSize;
    while (pos > 0 && this->relation(k, this->elements[pos - 1].first)) {
        this->elements[pos] = this->elements[pos - 1];
        pos--;
    }
    this->elements[pos] = make_pair(k, v);
    this->mapSize++;
    return NULL_TVALUE;
}

//BC: T(1), element found on the first position
//WC: T(n), element not found
//TC: T(n), linear search
TValue SortedMap::search(TKey k) const {
    for (int i = 0; i < this->mapSize; i++) {
        if (this->elements[i].first == k) {
            return this->elements[i].second;
        }
    }
    return NULL_TVALUE;
}

//BC = WC = TC = T(n)
TValue SortedMap::remove(TKey k) {
    for (int i = 0; i < this->mapSize; i++) {
        if (this->elements[i].first == k) {
            TValue oldValue = this->elements[i].second;
            for (int j = i; j < this->mapSize - 1; j++) {
                this->elements[j] = this->elements[j + 1];
            }
            this->mapSize--;
            return oldValue;
        }
    }
    return NULL_TVALUE;
}

//BC = WC = TC = T(1)
int SortedMap::size() const {
    return this->mapSize;
}

//BC = WC = TC = T(1)
bool SortedMap::isEmpty() const {
    return this->mapSize == 0;
}

//BC = WC = TC = T(1)
SMIterator SortedMap::iterator() const {
    return SMIterator(*this);
}

SortedMap::~SortedMap() {
    delete[] this->elements;
}

//BC = WC = TC = T(n)
void SortedMap::resize() {
    TElem* newElements = new TElem[this->mapSize + 1];
    for (int i = 0; i < this->mapSize; i++) {
        newElements[i] = this->elements[i];
    }
    delete[] this->elements;
    this->elements = newElements;
}
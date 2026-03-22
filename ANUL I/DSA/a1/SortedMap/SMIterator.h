#pragma once
#include "SortedMap.h"

//DO NOT CHANGE THIS PART
class SMIterator{
	friend class SortedMap;
private:
	const SortedMap& map;
	SMIterator(const SortedMap& mapionar);
	int currentPosition;


public:
	void first();
	void next();
	bool valid() const;
    TElem getCurrent() const;

	//moves the current element from the iterator k steps backeard or makes the iterator invalid if there
	//are less than k elements left until the beginning of the SortedMap
	//throws: exception if the iterator is not valid when the operation is called or if k is negative or zero
	void jumpBackward(int k);
};


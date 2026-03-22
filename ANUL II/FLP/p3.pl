
% Write a program to generate the list of all subsets of sum S 
% with the elements of a list (S - given).
% Eg: [1,2,3,4,5,6,10] si S=10 => 
% [[1,2,3,4], [1,4,5], [2,3,5], [4,6], [10]] (not necessary in this order)

% subsetSum(l1...ln, s) = [], s == 0
%	= l1 U subsetSum(l2...ln, s - l1), s >= l1
%	= subsetSum(l2...ln, s)

subsetSum([], 0, []).
subsetSum([H|T], S, [H|Res]):-
    S1 is S - H,
    S1 >= 0,            
    subsetSum(T, S1, Res).
subsetSum([_|T], S, Res):- subsetSum(T, S, Res).


main(L, S, Res):- 
    findall(PartRes, subsetSum(L, S, PartRes), Res).
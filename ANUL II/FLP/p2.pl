% a. Determine the position of the maximal element of a linear list. 
% Eg.: maxpos([10,14,12,13,14], L) produces L = [2,5].
% findMax(l1...ln, current, mx) =
% 	= mx, n == 0
%	= findMax(l2...ln, l1, mx), l1 > current
%	= findMax(l2...ln, current, mx), otherwise

findMax([], X, X).
findMax([H|T], Current, Res):- H > Current, !, findMax(T, H, Res).
findMax([H|T], Current, Res):- H =< Current, findMax(T, Current, Res).

findMax([H|T], Res):- findMax(T, H, Res).

% maxPos(l1...ln, pos) =
%	= [], n == 0
%	= pos U maxPos(l2...ln, pos + 1), l1 == findMax(l1...ln)
%	= maxPos(l2...ln, pos + 1), otherwise

maxPos([], [], _, _).
maxPos([Max|T], [Pos|Res], Max, Pos):- Pos1 is Pos + 1, maxPos(T, Res, Max, Pos1).
maxPos([H|T], Res, Max, Pos):- H \= Max, Pos1 is Pos + 1, maxPos(T, Res, Max, Pos1).

maxPos([H|T], Res):- findMax([H|T], Max), maxPos([H|T], Res, Max, 1). 

% b. For a heterogeneous list, formed from integer numbers and list of numbers, replace every sublist with the 
% position of the maximum element from that sublist.
% [1, [2, 3], [4, 1, 4], 3, 6, [7, 10, 1, 3, 9], 5, [1, 1, 1], 7] =>
% [1, [2], [1, 3], 3, 6, [2], 5, [1, 2, 3], 7]
% main(l1...ln) = 
% 	= [], n == 0
%	= maxPos(l1...ln) U main(l2...ln), is_list(l1) == true
%	= l1 U main(l2...ln), otherwise

main([], []).
main([H|T], [ResH|ResT]):- is_list(H), maxPos(H, ResH), main(T, ResT).
main([H|T], [H|ResT]):- \+(is_list(H)), main(T, ResT).


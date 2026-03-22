; ----------------------------------------------- 2 --------------------------------------------------

; a) Write a function to return the product of two vectors.

; f(a1...an, b1....bn)
;   = 0, if n == 0
;   = a1 * b1 + f(a2...an, b2...bm)

(defun dotProd (l1 l2)
  (cond
    ((null l1) 0)
    (T (+ (* (car l1) (car l2)) (dotProd (cdr l1) (cdr l2))))
  )
)

(print (dotProd '(1 2 3) '(4 5 6)))

; b) Write a function to return the depth of a list. Example: the depth of a linear list is 1.

; f(l1...ln) = 1, n == 0
;   = 1 + f(l2...ln), if l1 is list
;   = f(l2...ln), if l1 is atom

(defun listDepth(l)
  (cond
    ((null l) 1)
    ((listp (car l)) (+ 1 (listDepth(cdr l))))
    (T (listDepth (cdr l)))
  )
)

(print (listDepth '(A (B) (C D E F (G H)) (I))))

; Write a function to sort a linear list without keeping the double values.
; insertUnique(x, l1...ln) = x, n == 0
;   = l1...ln, x == l1
;   = x U l1...ln, x < l1
;   = l1 U insertUnique(x, l2...ln), otherwise

(defun insertUnique (x l)
  (cond
    ((null l) (list x))
    ((= x (car l)) l)
    ((< x (car l)) (cons x l))
    (T (cons (car l) (insertUnique x (cdr l))))
  )
)

; sortUnique(l1...ln) = [], n == 0
;   = insertUnique(l1, sortUnique(l2...ln)), otherwise

(defun sortUnique (l)
  (cond
    ((null l) nil)
    (T (insertUnique (car l) (sortUnique (cdr l))))
  )
)

(print (sortUnique '(4 2 5 2 3 4 1)))


; Write a function to return the intersection of two sets.

; isMember(x, l1...ln) = false, n == 0
;   = true, x == l1
;   = isMember(x, l2...ln), otherwise

(defun isMember (x l)
  (cond 
    ((null l) nil)
    ((eq x (car l)) T)
    (T (isMember x (cdr l)))
  )
)

(print (isMember 5 '(1 2 3 4)))

; intersect(a1...an, b1...bm) = [], n == 0 or m == 0
;   = a1 U intersect(a2...an, b1...bm), isMember(a1, b1....bm) == true
;   = intersect(a2...an, b1...bm), otherwise

(defun intersect (l1 l2)
  (cond
    ((or (null l1) (null l2)) nil)
    ((isMember (car l1) l2) (cons (car l1) (intersect (cdr l1) l2)))
    (T (intersect (cdr l1) l2))
  )
)

(print (intersect '(1 2 3 4) '(3 4 5 6)))
(print (intersect '(A B C) '(B D A)))
(print (intersect '(A B C) '(D E F)))

; ----------------------------------------------- 7 ---------------------------------------------------- 

; Write a function to eliminate the n-th element of a linear list

; removeKth(l1...ln, k) = [], n == 0
;   = l1 U removeKth(l2...ln, k - 1), k != 1
;   = removeKth(l2...ln, k - 1), k == 1


(defun removeKth (l k)
  (cond
    ((null l) nil)
    ((= k 1) (removeKth (cdr l) (- k 1)))
    (T (cons (car l) (removeKth (cdr l) (- k 1))))
  )
)


(print (removeKth '(1 2 3 4) 2))


; Write a function to determine the successor of a number represented digit by digit as a list, without 
; transforming the representation of the number from list to number. Example: (1 9 3 5 9 9) --> (1 9 3 6 0 
; 0)

; myAppend(a1....an, b1...bm) = b1...bm, n == 0
;   = a1....an, m == 0
;   = a1 U myAppend(a2...an, b1...bm), otherwise

(defun myAppend (l1 l2)
  (cond
    ((null l1) l2)
    ((null l2) l1)
    (T (cons (car l1) (myAppend (cdr l1) l2)))
  )
)

(print (myAppend '(1 2 3 4) '(4 5 6)))

; myReverse(l1...ln) = [], n == 0
;   = myReverse(l2...ln) U l1 otherwise

(defun myReverse (l)
  (cond
    ((null l) nil)  
    (T (myAppend (myReverse (cdr l)) (list (car l))))
  )
)

(print (myReverse '(1 2 3 4)))


;(1 9 3 5 9 9) -> (9 9 5 3 9 1)

; next(l1...ln, carry, flag) = carry, n == 0
;   = (l1 + 1) % 10 + carry U next(l2...ln, 1, 0), l1 + 1 == 10, flag == 1
;   = (l1 + carry) % 10 U next(l2...ln, 1, 0), l1 + carry == 10, flag == 0
;   = (l1 + carry) % 10 U next(l2...ln, 0, 0), otherwise

(defun next (l carry flag)
  (cond
    ((null l) (list carry))
    ((and (eq (+ 1 (car l)) 10) (eq flag 1)) (cons (+ carry (mod (+ 1 (car l)) 10)) (next (cdr l) 1 0)))
    ((and (eq (+ carry (car l)) 10) (eq flag 0)) (cons (mod (+ (car l) carry) 10) (next (cdr l) 1 0)))
    (T (cons (mod (+ (car l) carry) 10) (next (cdr l) 0 0)))
  )
)



(print (myReverse (next '(9 9 9 9 9 9) 0 1)))


; Write a function to return the set of all the atoms of a list.
; Exemplu: (1 (2 (1 3 (2 4) 3) 1) (1 4)) ==> (1 2 3 4)

; liniarize(l1...ln) = [], n == 0
;   = l1 U liniarize(l2...ln), l1 is atom
;   = liniarize(l1) U liniarize(l2...ln), l1 is list

(defun liniarize (l)
  (cond
    ((null l) nil)
    ((listp (car l)) (myAppend (liniarize (car l)) (liniarize (cdr l))))
    (T (cons (car l) (liniarize (cdr l))))
  )
)

; (print (liniarize ' (1 (2 (1 3 (2 4) 3) 1) (1 4))))

; atomSet(l1...ln, rez) = [], n == 0
;   = atomSet(l2...ln, l1 U rez), ! isMember(l1, rez)
;   = atomSet(l2...ln, rez), otherwise

(defun atomSet (l rez)
  (cond
    ((null l) rez)
    ((not (isMember (car l) rez)) (atomSet (cdr l) (cons (car l) rez)))
    (T (atomSet (cdr l) rez))
  )
)


(print (atomSet (liniarize ' (1 (2 (1 3 (2 4) 3) 1) (1 4))) nil))


; d) Write a function to test whether a linear list is a set.

; isSet(l1...ln) = true, n == 0
;   = false, isMember(l1, l2...ln)
;   = isSet(l2...ln), otherwise

(defun isSet (l)
  (cond
    ((null l) t)
    ((isMember (car l) (cdr l)) nil)
    (t (isSet (cdr l)))
  )
)

(print (isSet '(1 2 3 4 1)))


; ------------------------------------------------- 9 -------------------------------------------------

; a) Write a function that merges two sorted linear lists and keeps double values.

; myMerge(a1...an, b1...bm)= a1...an, m == 0 and n != 0
;   = b1...bm, n == 0 and m != 0
;   = [], n == 0 and m == 0
;   = a1 U myMerge(a2...an, b1...bm), a1 < b1
;   = b1 U myMerge(a1...an, b2...bm), b1 < a1
;   = a1 U b1 U myMerge(a2...an, b2...bm), a1 == b1

(defun myMerge (a b)
  (cond
    ((and (null a) (null b)) nil)
    ((null a) b)
    ((null b) a)
    ((< (car a) (car b)) (cons (car a) (myMerge (cdr a) b)))
    ((< (car b) (car a)) (cons (car b) (myMerge a (cdr b))))
    ((= (car a) (car b)) (cons (car a) (cons (car b) (myMerge (cdr a) (cdr b)))))
  )
)


(print (myMerge '(1 2 3 4 5) '(1 3 5 6)))

; b) Write a function to replace an element E by all elements of a list L1 at all levels of a given list L.

; replaceWithL(l1...ln, e, a1...am) = [], n == 0
;   = a1...am U replaceWithL(l2...ln, e, a1...am), l1 is atom and l1 == e
;   = l1 U replaceWithL(l2...ln, e, a1...am), l1 is atom and l1 != e
;   = replaceWithL(l1, e, a1...am) U replaceWithL(l2...ln, e, a1...am), l1 is list

(defun replaceWithL (l e a)
  (cond
    ((null l) nil)
    ((and (atom (car l)) (not (eq (car l) e))) (cons (car l) (replaceWithL (cdr l) e a)))
    ((and (atom (car l)) (eq (car l) e)) (myAppend a (replaceWithL (cdr l) e a)))
    ((listp (car l)) (cons (replaceWithL (car l) e a) (replaceWithL (cdr l) e a)))
  )
)

(print (replaceWithL '(A B C D (A B (B A))) 'A '(1 2 3)))

; c) Write a function to determines the sum of two numbers in list representation, and returns the 
; corresponding decimal number, without transforming the representation of the number from list to 
; number.


; 1 9 9 9     9 9 9 1
;     2 3     3 2
; 2 0 2 2     2 2 0 2

; sum(a1...an, b1...bm, carry) = carry, n == 0, m == 0
;   = (b1 + carry) % 10 U sum(a1...an, b2....bm, (b1 + carry) / 10), n == 0
;   = (a1 + carry) % 10 U sum(a2...an, b1....bm, (a1 + carry) / 10), m == 0
;   = (a1 + b1 + carry) % 10 U sum(a2...an, b2...bm, (a1 + b1 + carry) / 10), otherwise

(defun sum (a b carry)
  (cond
    ((and (and (null a) (null b)) (= carry 0)) nil)
    ((and (and (null a) (null b)) (not (= carry 0))) (list carry))
    ((null a) (cons (mod (+ (car b) carry) 10) (sum a (cdr b) (floor (+ (car b) carry) 10))))
    ((null b) (cons (mod (+ (car a) carry) 10) (sum (cdr a) b (floor (+ (car a) carry) 10))))
    (t (cons (mod (+ (car a) (car b) carry) 10) (sum (cdr a) (cdr b) (floor (+ (car a) (car b) carry) 10)) 
    ))
  )
)
(print
 (myReverse
  (sum (myReverse '(9 9 9 9))
       (myReverse '(2 3))
       0)))

; d) Write a function to return the greatest common divisor of all numbers in a linear list

; gcd(a, b) = a, b == 0
;   = gcd(b, a % b), otherwise

(defun myGcd (a b)
  (cond
    ((= b 0) a)
    (t (myGcd b (mod a b)))
  )
)

; gcdList(l1...ln) = 0, n == 0
;   = myGcd(l1, gcdList(l2...ln)), otherwise


(defun gcdList (l)
  (cond
    ((null l) 0)
    (t (myGcd (car l) (gcdList (cdr l))))
  )
)

(print (gcdList '(24 36 60 12)))


; ------------------------------------------------- 10 --------------------------------------------------

; c) Write a function to compute the result of an arithmetic expression memorised 
; in preorder on a stack. Examples:
; (+ 1 3) ==> 4 (1 + 3)
; (+ * 2 4 3) ==> 11 [((2 * 4) + 3)
; (+ * 2 4 - 5 * 2 2) ==> 9 ((2 * 4) + (5 - (2 * 2))


; reduceStack(l1...ln) = reduceStack(l1 l3 l2 U l4...ln), where l3 is an operator, l1 l2 numberp
;   = l1...ln otherwise

(defun reduceStack (stack)
  (cond
    ((and (numberp (car stack))
          (numberp (cadr stack))
          (not (numberp (caddr stack))))
     (reduceStack
      (cons
       (cond
         ((eq (caddr stack) '+) (+ (cadr stack) (car stack)))
         ((eq (caddr stack) '-) (- (cadr stack) (car stack)))
         ((eq (caddr stack) '*) (* (cadr stack) (car stack)))
         ((eq (caddr stack) '/) (/ (cadr stack) (car stack))))
       (cdddr stack))))
    (t stack)
    
  )
)

; evaluate(l1...ln, stack, cnt) = 0, n == 0
;   = evaluate(l2...ln, l1 U stack, 0), l1 is operator
;   = evaluate(l2...ln, l1 U stack, 1), l1 is number and cnt == 0
;   = evaluate(l2...ln, rez U stack, 1), l1 is number and cnt == 1, where rez is the result of the expression

(defun evaluate (l stack cnt)
  (cond
    ((null l) (reduceStack stack))
    ((not (numberp (car l))) (evaluate (cdr l) (cons (car l) stack) 0))
    ((and (numberp (car l)) (= cnt 0)) (evaluate (cdr l) (cons (car l) stack) 1))
    ((and (numberp (car l)) (= cnt 1)) (evaluate (cdr l) (cons
             (cond
               ((eq (cadr stack) '+) (+ (car stack) (car l)))
               ((eq (cadr stack) '-) (- (car stack) (car l)))
               ((eq (cadr stack) '*) (* (car stack) (car l)))
               ((eq (cadr stack) '/) (/ (car stack) (car l)))
              )
              (cddr stack)) 1)
  
  )
  (t 0)
)
)

(print (evaluate '(+ 1 3) 'nil 0))

(print (evaluate '(+ * 2 4 3) 'nil 0))

(print (evaluate '(+ * 2 4 - 5 * 2 2) 'nil 0))


















































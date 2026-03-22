; a) Write a function that inserts in a linear list a given atom A after the 2nd, 4th, 6th, ... element.

; insertAfterEven(l1...ln, a, poz) = [], n == 0
;   = l1 U insertAfterEven(l2...ln, a, poz + 1), poz % 2 == 1
;   = l1 U a U insertAfterEven(l2...ln, a, poz + 1), poz % 2 == 0

(defun insertAfterEven(l elem poz)
  (cond
    ((null l) nil)
    ((= (mod poz 2) 1) (cons (car l) (insertAfterEven (cdr l) elem (+ poz 1))))
    (T (cons (car l) (cons elem (insertAfterEven (cdr l) elem (+ poz 1)))))
  )
)

(print "a)")
(print (insertAfterEven '(1 2 3 4 5 6 7 8 9 10) 120 1))

; insertAfterEven(l1...ln, a, flag) = [], n == 0
;   = l1 U insertAfterEven(l2...ln, a, 1), flag == 0
;   = l1 U a U insertAfterEven(l2...ln, a, 0), flag == 1

(defun insertAfterEven2(l elem flag)
  (cond
    ((null l) nil)
    ((= flag 1) (cons (car l) (insertAfterEven2 (cdr l) elem 0)))
    (T (cons (car l) (cons elem (insertAfterEven2 (cdr l) elem 1))))
  )
)

(print (insertAfterEven2 '(1 2 3 4 5 6 7 8 9 10) 120 1))

; b) Write a function to get from a given list the list of all atoms, on any 
; level, but reverse order. Example:
; (((A B) C) (D E)) ==> (E D C B A)

; myAppend(a1...an, b1...bm) = b1...bm, n == 0
;   = a1...an, m == 0
;   = a1 U myAppend(a2...an, b1...bm), otherwise

(defun myAppend (l1 l2)
  (cond
    ((null l1) l2)
    ((null l2) l1)
    (T (cons (car l1) (myAppend (cdr l1) l2)))
  )
)


; exctractFromLevels(l1...ln) = [], n == 0
; 	= l1 U exctractFromLevel(l2...ln), !isList(l1)
;	= myappend(exctractFromLevel(l1), exctractFromLevel(l2...ln)), isList(l1)


(defun exctractFromLevels (l)
  (cond
    ((null l) nil)
    ((not (listp (car l))) (cons (car l) (exctractFromLevels (cdr l))))
    (T (myAppend (exctractFromLevels (car l)) (exctractFromLevels (cdr l))))
  )
)


; myReverse(l1...ln) = [], n == 0
;	= myReverse(l2...ln) U l1 otherwise

(defun myReverse (l)
  (cond
    ((null l) nil)
    (T (myAppend (myReverse (cdr l)) (list (car l))))
  )
)

; mainB(l1...ln) = myReverse(exctractFromLevels(l1...ln))

(defun mainB (l)
  (myReverse (exctractFromLevels l))
)

(print "b)")
(print (mainB ' (((1 2) 3) (4 5))))


; c) Write a function that returns the greatest common divisor of all numbers in a nonlinear list.

; euclid(a, b) = a, b == 0
;   = euclid(b, a % b), b > 0

(defun euclid (a b)
  (cond
  ((= b 0) a)
  (T (euclid b (mod a b)))
  )
)

; gcdList(l1...ln) = l1, n == 1
;   = euclid(l1, gcdList(l2...ln)), otherwise

(defun gcdList (l)
  (cond
    ((null (cdr l)) (car l))
    (T (euclid (car l) (gcdList (cdr l))))
  )
)

; mainC(l1...ln) = gcdList(exctractFromLevels(l1...ln))
(defun mainC (l)
  (gcdList (exctractFromLevels l))
)

(print "c)")
(print (mainC '(48 (16 (8 (4))) 32)))

; d) Write a function that determines the number of occurrences of a given atom in a nonlinear list

; cntNumber(l1...ln, x) = 0, n == 0
;   = 1 + cntNumber(l2...ln, x), l1 == x
;   = cntNumber(l2...ln, x), l1 != x

(defun cntNumber (l elem)
  (cond
    ((null l) 0)
    ((= (car l) elem) (+ (cntNumber (cdr l) elem) 1))
    (T (cntNumber (cdr l) elem))
  )
)

; mainD(l1...ln, x) = cntNumber(exctractFromLevels(l1...ln), x)

(defun mainD (l elem)
  (cntNumber (exctractFromLevels l) elem)
)

(print "d)")
(print (mainD '(1 5 (5 2 (3 5)) (4 (5 (6 5)))) 5))

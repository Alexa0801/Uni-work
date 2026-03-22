; Write a function that returns the maximum of numeric atoms in a list, at any level

; maxi(a, b) = a, a > b
;   = b, otherwise

(defun maxi (a b)
  (cond
  ((null a) b)
  ((null b) a)
  ((> a b) a)
  (T b)
  )
)

;(print (maxi 5 -2))

; maxList(l1....ln) = [], n == 0
;   = maxi(l1, maxList(l2...ln)), otherwise   

(defun maxList (lst)
  (cond
    ((null lst) nil)
    (t (maxi (car lst) (maxList (cdr lst))))
  )
)

; maxAtoms(l) = [], l == null
;   = l, if l is numeric
;   = null, if l is non-numeric atom
;   = maxList(maxAtoms(l1), ..., maxAtoms(ln)),  if l is a list and l = (l1...ln)

(defun maxAtoms (lst)
  (maxList
    (mapcar
      (lambda (x)
        (cond
          ((numberp x) x)
          ((listp x) (maxAtoms x))
          (t nil)
        )
      )
      lst)
    )
)

(print (maxAtoms '(3 a (7 (2 b) 9) (4 (10 c)) d)))
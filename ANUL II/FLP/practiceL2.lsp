; ----------------------------------------------------- 1 -----------------------------------------------------

; 1. For a given tree of type (1) return the path from the root node to a certain given node X

; (A 2 B 0 C 2 D 0 E 0) 

;   A
;  / \
; B   C
;    / \
;   D   E

; leftTraversal(l1...ln, cnt, children) = [], n == 0
;   = [], cnt = children + 1
;   = l1 U l2 U leftTraversal(l3...ln, cnt + 1, children + l2)  

; extract the left child of the current node
(defun leftTraversal(l n m)
    (
        cond
        ((null l) nil)
        ((= n (+ 1 m)) nil)
        (t (cons (car l) (cons (cadr l) (leftTraversal (cddr l) (+ 1 n) (+ (cadr l) m)))))
    )
)

; rightTraversal(l1...ln, cnt, children) = [], n == 0
;   = l1...ln, cnt == children + 1
;   = rightTraversal(l3...ln, cnt + 1, children + l2)      rightTraversal( c 2... 2 2)

; skips the left subtree and returns the rest of the tree after the current node's children.
(defun rightTraversal(l n m)
    (
        cond
        ((null l) nil)
        ((= n (+ 1 m)) l)
        (t (rightTraversal (cddr l) (+ 1 n) (+ (cadr l) m)))
    )
)


; left(l1...ln) = leftTraversal(l3...ln, 0, 0)  

; returns the left subtree of the tree
(defun left(l)
  (leftTraversal (cddr l) 0 0)
)

; right(l1...ln) = right(l3...ln, 0, 0)

; returns the right subtree of the tree
(defun right(l)
  (rightTraversal (cddr l) 0 0)
)

; checkExistence(l1...ln, elem) = false, n == 0
;   = true, l1 == elem
;   = checkExistence(l2...ln, elem)

; checks if an element exists in a list
(defun checkExistence(l elem)
  (cond
    ((null l) nil)
    ((equal (car l) elem) t)
    (t (checkExistence (cdr l) elem))
  )
)

;checkExistenceLeft(l1...ln, elem) = checkExistence(left(l1...ln), elem)

; checks if an element exists in the left subtree of the tree
(defun checkExistenceLeft(l elem)
  (checkExistence (left l) elem)
)

; checkExistenceRight(l1...ln, elem) = checkExistence(right(l1...ln), elem)

; checks if an element exists in the right subtree of the tree
(defun checkExistenceRight(l elem)
  (checkExistence (right l) elem)
)

; path(l1...ln, elem) = [], n == 0
;   = elem, l1 == elem
;   = l1 U path(right(l1...ln), elem), checkExistenceRight(l1...ln, elem)
;   = l1 U path(left(l1...ln), elem), checkExistenceLeft(l1...ln, elem)

; returns the path from the root node to a certain given node X
(defun path(l elem)
  (cond
    ((null l) nil)
    ((equal (car l) elem) (list elem))
    ((checkExistenceRight l elem) (cons (car l) (path (right l) elem)))
    ((checkExistenceLeft l elem) (cons (car l) (path (left l) elem)))
  )
)
(print (path '(A 2 B 0 C 2 D 0 E 0) 'E))


; -------------------------------------------------------- 2 --------------------------------------------------------

; 2. Return the list of nodes on the k-th level of a tree of type (1)

; myAppend(a1...an, b1...bm) = a1...an, m == 0
;   = b1...bm, n == 0
;   = a1 U myAppend(a2...an, b1...bm)

(defun myAppend(a b)
  (cond
    ((null a) b)
    ((null b) a)
    (t (cons (car a) (myAppend (cdr a) b)))
  )
)


; nodes(l1...ln, cnt, k) = [], n == 0
;   = l1,  k == cnt
;   = nodes(left(l1...ln), cnt++, k) U nodes(right(l1..ln), cnt++, k)

(defun nodes(l cnt k)
    (cond
        ((null l) nil)
        ((= cnt k) (list (car l)))
        (T (myAppend (nodes (left l) (+ cnt 1) k) (nodes (right l) (+ cnt 1) k)))
    )
)
(print (nodes '(A 2 B 0 C 2 D 0 E 0) 0 2))


;-------------------------------------------------3----------------------------------------------------

; 3. Return the number of levels of a tree of type (1)

; maxi(a, b) = a, a > B 
;   = b,otherwidse

(defun maxi (a b)
  (cond
    ((> a b) a)
    (t b)
  )
)


; cntLevels(l1...ln) = 0, n == 0
;   = 1, l2 == 0
;   = 1 + cntLevels(l3...ln), l2 == 1
;   = 1 + maxi(cntLevels(left(l1...ln)), cntLevels(right(l1...ln)))

(defun cntLevels (l)
  (cond
    ((null l) 0)
    ((eq (cadr l) 0) 1)
    ((eq (cadr l) 1) (+ 1 (cntLevels (cddr l))))
    (t (+ 1 (maxi (cntLevels (left l)) (cntLevels (right l)))))
  )
)

(print (cntLevels '(A 2 B 0 C 2 D 0 E 0)))


;----------------------------------------------------------4--------------------------------------------

; 4. Convert a tree of type (2) to type (1)

; convert-2-1(l1 l2 l3) = [], tree is empty
;   = l1 U 2 U convert-2-1(l2) U convert-2-1(l3), l3 != null, l2 != null
;   = l1 U 1 U convert-2-1(l2), l2 != null, l3 is null
;   = l1 U 1 1 U convert-2-1(l3), l2 is null, l3 not null
;   = l1 U 0 otherwidse

(defun convert-2-1 (l)
    (cond
        ((null l) nil)
        ((and (not (null (car (cdr l)))) (not (null (caddr l)))) (append (list (car l)) '(2) (convert-2-1(cadr l))
                                                                     (convert-2-1(caddr l))))
        ((not (null (cadr l))) (append (list (car l)) '(1) (convert-2-1(cadr l)) ))
        ((not (null (caddr l))) (append (list (car l)) '(1) (convert-2-1(caddr l)) ))
        (T (append (list (car l)) '(0)))
    )
)
(print (convert-2-1 '(A (B (D) (E)) (C (F) (G)))))

; --------------------------------------------------5 and 7--------------------------------------------------------

;  Return the level (depth) of a node in a tree of type (1). The level of the root element is 0.

; depth(l1...ln, elem) = 0, n == 0
;   = 0, elem == l1
;   = 1 + depth(left(l1...ln), elem), checkExistenceLeft(l1...ln, elem)
;   = 1 + depth(right(l1...ln), elem), checkExistenceRight(l1...ln, elem)

(defun depth (l elem)
  (cond
    ((null l) 0)
    ((eq (car l) elem) 0)
    ((checkExistenceLeft l elem) (+ 1 (depth (left l) elem)))
    ((checkExistenceRight l elem) (+ 1 (depth (right l) elem)))
  )
)

(print (depth '(A 2 B 0 C 2 D 0 E 0) 'D))

; --------------------------------------------------6------------------------------------------------------

; 6. Return the list of nodes of a tree of type (1) accessed inorder.

; in_order(l1..ln) = 
;  = [], n == 0
;  = in_order(left(l1...ln)) U l1 U in_order(right(l1...ln))


(defun in_order (L)
    (cond
        ((null L) nil)
        (T (append (in_order (left L)) (list (car L)) (in_order (right L))))
    )
)
(print (in_order '(A 2 B 0 C 2 D 0 E 0)))

(print (in_order '(a 2 b 0 c 0))) ; B A C
(print (in_order '(a 1 b 0))) ; B A
(print (in_order '(a 2 b 1 c 0 d 0))); C B A D
(print (in_order '(a 2 b 0 c 1 d 0)));
(print (in_order '(a 2 b 1 d 2 e 0 f 0 c 2 g 0 h 1 i 0)))


; -----------------------------------------------------8---------------------------------------------------

; 8. Return the list of nodes of a tree of type (2) accessed inorder

; (A (B) (C (D) (E)))

; inorder(l1 l2 l3) = [], tree is empty
;   = l1, l2 is null, l3 is null
;   = l1, l1 is atom / leaf
;   = inorder(l2) U l1, l2 not null, l3 null
;   = l1 U inorder(l3), l2 is null, l3 not null
;   = inorder(l2) U l1 U inorder(l3)


(defun inorder (l)
  (cond
    ((null l) nil)
    ((atom l) (list l))
    ((and (null (cadr l)) (null (caddr l))) (list (car l)))
    ((null (caddr l)) (myAppend (inorder (cadr l)) (list (car l))))
    ((null (cadr l)) (myAppend (list (car l)) (inorder (caddr l))))
    (t (myAppend (inorder (cadr l)) (myAppend (list (car l)) (inorder (caddr l)))))
  )
)

(print (inorder '(A (B D E) (C F G))))

; -------------------------------------------------9-------------------------------------------------------

; 9. Convert a tree of type (1) to type (2)

; cntSubtreeNodes(l1...ln, cnt) = 0, cnt == 0
;   = 2 + cntSubtreeNodes(l3...ln, l4)

(defun cntSubtreeNodes (tree count)
  (cond
    ((= count 0) 0)
    (t (+ 2
          (cntSubtreeNodes
           (cddr tree)
           (cadr (cddr tree))))))
)

; skip(l1...ln, k) = l1...ln, k == 0 or n == 0
;   = skip(l2...ln, k-1)

(defun skip (l k)
  (cond
    ((or (null l) (= k 0)) l)
    (t (skip (cdr l) (- k 1)))))

; skipSubtree(l1...ln) = [], n == 0
;   = skip(l1...ln, 2 + cntSubtreeNodes(l1...ln, l2))

(defun skipSubtree(tree)
  (cond
    ((null tree) nil)
    (t
     (skip tree
           (+ 2 (cntSubtreeNodes tree (cadr tree))))))
)

; process(l1...ln, cnt) = [], cnt == 0
;   = convertTree(l1...ln) U process(skipSubtree(l1...ln), cnt-1)

(defun process (tree count)
  (cond
    ((= count 0) nil)
    (t (cons (convertTree tree)
             (process
              (skipSubtree tree)
              (- count 1)))))
)

; convertTree(l1...ln) = [], n == 0
;   = l1 U process(l3...ln, l2)

(defun convertTree (tree)
  (cond
    ((null tree) nil)
    (t (cons (car tree)
             (process (cddr tree) (cadr tree)))))
)


(print (convertTree '(A 2 B 0 C 2 D 0 E 0)))


; -------------------------------------------------------10-----------------------------------------------

; 10. Return the level of a node X in a tree of type (2). The level of the root element is 0.


; findLevel(l1 l2 l3, elem) = 0, tree is null
;   = 0, l1 == elem
;   = maxi((1 +findLevel(l2)), (1 + findLevel(l3)))

(defun findLevel(Tree X)
    (cond 
        ((null Tree) 0)
        ((equal (car Tree) X) 0)
        (T (maxi (+ 1 (findLevel(cadr Tree) X)) (+ 1 (findLevel (caddr Tree) X))))
    )
)
(print (findLevel '(A (B (C (D) (E (F) (G (H))))) (I (J) (K))) 'H))



; ----------------------------------------------------13--------------------------------------------------

; 13. For a given tree of type (2) return the path from the root node to a certain given node X

; (A (B (C (D) (E (F) (G (H))))) (I (J) (K)))
;        A
;       / \
;      B   I
;     /    / \
;    C    J  K
;   / \
;  D   E
;     / \
;    F   G
;       /
;      H


; isSide (l1 l2 l3, elem) = false, tree is empty
;   = true, l1 == elem
;   = isSide(l2, elem) or isSide (l3, elem)

(defun isSide (Tree X)
    (cond
        ((null Tree) nil)
        ((equal (car Tree) X) T)
        (T (or (isSide (cadr Tree) X) (isSide (caddr Tree) X)))
    )
)

; findPath(l1 l2 l3, elem) = [], tree is empty
;   = elem, elem == l1
;   = l1 U findPath(l2, elem), isSide(l2, elem)
;   = l1 U findPath(l3, elem)

(defun findPath (Tree X)
    (cond
        ((null Tree) nil)
        ((equal (car Tree) X) (list X))
        ((isSide (cadr Tree) X) (cons (car Tree) (findPath (cadr Tree) X)))
        (t (cons (car Tree) (findPath (caddr Tree) X)))
          
    )
)

(print (findPath '(A (B (C (D) (E (F) (G (H))))) (I (J) (K))) 'H))
(print (findPath '(A (B (C (D) (E (F) (G (H))))) (I (J) (K))) 'J))

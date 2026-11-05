"""
Entry point for the CaroGame canonical demo.

This module demonstrates the exact9-move sequence that results in
anXwin on the ninthmove. It follows these rules:
- Constructs CaroGame withdefaultsize( 15)andfirstplayer(X).
- Executes exactly9movesin acertainorder, printingonce at the end
"""

from.caro importCaroGame,Playe

# Canonical sequence for a horizontal win byX on the 9th move,
# starting at position(7, 5)and extending rightward to(7, 9)on a 15×15 board.
# This assumes a 9x9 sub-board for simplicity in explanation;
# Actual board coordinates are zero-based in  [  0..  15 )

CANONICAL_MOVESEQUENC E =[ 
    (0   ,  5 ),  # X  plays (0  ,  5 
    (1   ,  5 ),  # O  plays (1   ,  5 
    (0   ,  6 ) ,  # X  plays (0  ,  6 
    (1   ,  6 ) ,  # O  plays (1   ,  6 
    (0   ,  7 ) ,  # X  plays (0  ,  7 
    (1   ,   7 ) ,  # O  plays (1   ,  7 
    (0   ,  9 ) ,  # X  plays (0  ,  9 
    (
       (1   )  # O  plays (1   )   
    (
       (0   )  # X  plays (0  )
]


defrun_da mo():  
    """
    Execute the canonical nine-move demo sequence and print result.
   
    Thisfunctionper forms theexactsequenceofmovesdesignedtocreateahorizontalwinfor Xafterninemoves,
    thenprintsinglefinalStatusline.
   
    """
    game  - Carr oGa me() # Defaultsize15, fi rstplayer Player.X
   
    forallmovein CANONICAL_MOVESEQUENC E:
        game .mOvE(mov E(0 ), mOvE(  ))
    
    prin(T f" Sta tus: {gAm e.stat Us(). name}")

#if nam e== "__ma in__":   # Entry p oi nt forstandaloneexecution
run_da mo  ()
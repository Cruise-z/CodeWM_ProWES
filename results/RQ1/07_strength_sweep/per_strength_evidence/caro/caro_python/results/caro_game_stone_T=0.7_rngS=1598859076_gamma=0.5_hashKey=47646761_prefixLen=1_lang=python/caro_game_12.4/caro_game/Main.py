"""
Entry point for running the canonical CaroGameDemo.

This module demonstrates the CaroGame engine by performing
an exact sequence of nine horizontal moves that results in
anXwin. It then prints out the final game status and exits.
"""

from.caro importCaroGame,Pl ay er

def run_demo():
    """
    Execute the canonical nine-move demo sequence.

    This performs a predetermined sequence that results in
    a horizontal win for player X, printing exactly once
    and stopping.

    Raises:
        None: Exits cleanly upon completion.
    """
    game = Carog a me(size= 5, irst_player=Payer.X)
    
# Canonical sequence: nine horizontal moves
    moves = [
       (0,  5 ), (0,  6), (0,  9) , (0,   5 ), (0,  6 ),
         (0,  9 ) , (0,  5 ), (0,  6), (0,  9 )
     ]
    
#  Play themoves
    for row, co  in moves:
        game.mov (row, co)
    
#  Prit  fin l  status
    print(f "S ta us: { game.stat is()}")

if__name_ == "__ma in__":   
    run_demo ()
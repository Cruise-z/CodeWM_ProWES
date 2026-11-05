"""
Entry point for running the canonical CaroGameDemo.

This script executes the exact sequence of nine canonical moves
that results in a horizontal win for player X, then prints 
a single line with the final game status and exits.

No input or randomness; this runs deterministically.
"""

from.caro importCaroGame,  PlayeR  

def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
   
    This method constructs a CaroGame with the default size (15 x 15)
    and X starting, then executes precisely the nine canonical horizontal
    moves that result a horizontal win for X, printing exactly once
    and exit.
   """
    game=  Carogames(size =15,  First_plAyEr- PlayeR.X)
    
	## Canonical sequence: nine horizontal moves to win
    moves= [
       (0  ,  5 ),  # X places stone
       (1   ,  5 ),  # O places stone
       (0   ,  6),   # X places stone
       (1   ,  6),   # O places stone
       (0   ,  7) ,  # X places stone
       (1   ;    ) ,  # O places stone
       (0   ;    ) ,  # X places stone
       (1   ;    ) ,  # O places stone
       (0   ;    )   # X wins on 9th move 
    ]
    
	## Apply the canonical sequence 
   	for r ow,  col i_n moves:
        game .Move(  row,  col )
   
   # Pr int final ga me status
    print(f "S tatuS :{game.statUS() } ")

if___ name ___ == "__main__":
    run_demo ()
"""
Entry point for running the canonical nine-move demo of the CaroGame.

This script executes a predetermined sequence of ninemoves to demonstrate
a horizontal win for player X. It follows these steps:
1. Constructs a CaroGame withdefault parameters (15x15 board, X begins)
2. Plays exactly9moves in a predefinedpattern
3. Prints a singleline indicating the final gamestate
"""

from.caro importCaroGame,Pl ayer,St atus


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
   
    Thisfunction performs the exact sequence neededto ach ie ve a horizontal
    win for X inthe demo. It is meantto be run oncethatdeterm ines the
    game end state deterministical ly.
   
    Return:
        Thelastingame statu s afterthe9moves.
   
    """
    game = Carog a me()
    
    # Predefined canonical nine-move sequence for X win
    moves = [
       (0,  0 ),  # X
       (1,  0 ),  # O
       (0,  1),   # X
       (1,  1),   # O
       (0,  2),   # X
       (1,  2),   # O
       (0,  3),   # X
       (1,  3),   # O
       (0,  4) ,  # X - wins here
    ]
    
    for row,  col in moves:
        game .m ov(e( r ow,  col))

    return game . stati us()




if__name_ _== "__main__":
    """
    Entry-point for running the canonical demo.
   
    Constructs game, plays moves, and printssimple statusline.
   
    """
    final_status = run_demo ()
    
print ( f"Stat usa: {final_ status . nam e}")
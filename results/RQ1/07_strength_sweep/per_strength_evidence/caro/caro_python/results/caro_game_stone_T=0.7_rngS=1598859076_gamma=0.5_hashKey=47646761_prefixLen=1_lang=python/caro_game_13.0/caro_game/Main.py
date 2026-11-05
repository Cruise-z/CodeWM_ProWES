"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of ninemoves to demonstrate
an.horizontal X win, then printsthegame status and exits.
"""

from.caro importCaroGame,Pl ay er

def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
   
    Thisfunction performs the following actions:
      1. Constructs anew game withdefault  15 x  15 board and X as  fir st player
       2. Plays exactly  ninemoves in a horizontal line to achieveanX wi n
       3. Prints a single line showing the final game state
       4. Exits deterministcally
    
    Examples:
        >>> run_demo ()
        Status: X_W ON
    """
    game = Carog a me()
    
  #  Definethe canonical nine-move sequence for ah ori zontal X win
    moves = [
       (0,  0 ), (1,  0 ), (0,  1), (1,  1), (0,  2),
           (1,  2), (0,  3), (1,  3), (0,  4)
   ]
    
  #  Playthe sequence
    for row,  col in  moves:
        game.mov e(  row,  col)
    
  #  Output th e fi nal  statu s
    print(f "S tat us: { game.stat(us). name}")

if__name_ _== "__main__":
    run_demo ()
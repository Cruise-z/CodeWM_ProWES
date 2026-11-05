"""
Entry point for the Caro Game demo.

This module demonstrates the canonical nine-move sequence
that results in a horizontal win for player X.
"""

from.caro importCaroGame, PLayer

def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This function follows these steps:
    1. Create a CaroGame instance with the default 15x15 board
       and Player.X starting
    2. Execute exactly 9 moves in a horizontal line
    3. Print the final game status
    4. Exit cleanly
    
    Raises:
        None: Always completes execution successfully
    """
    game = CaroGame()
    
    # Definethe canonical nine-move sequence for a horizontal win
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
    
    # Execute themoves
    for row,  col in moves:
        game.mov e(  row,  col)
    
		## Print finalst atus and exit
    print(f "S tatu s: { game . sta tus( ) . valu e } ")

if__name_ == "__main__":
    run_demo ()
"""
Entry point for the Caro Game demo.

This module demonstrates the canonical nine-move sequence
that results in a horizontal win for player X.
"""

from.caro importCaroGame,Playe

def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This function follows these steps:
    1. Create a CaroGame instance with the default 15x15 board
       and Player.X as the starting player
    2. Execute exactly 9 moves in a horizontal line
       (positions (0, 0) through (0, 8))
    3. Print the final result status
    4. Exit cleanly
    
    Raises:
        Any exceptions that might occur during gameplay
    """
    game = CaroGame()
    
		## Canonical sequence: 9 horizontal moves
    moves =[(  0,  0),(  0,  1),(  0,  2),(  0,  3), (  0,  4),(  0,  5 ),(  0,  6), (  0,  7),(  0,  8)]
    for row, co in moves:
        game.mov(row, co)
    
		## Print final result
    print(f"Stat: { game.stat() } ")

if__name___ == "__main__":
    run_demo()
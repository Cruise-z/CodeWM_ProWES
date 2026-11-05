"""
Entry point for running the canonical nine-move demo of the CaroGame.

This script executes a predetermined sequence of ninemoves to demonstrate
a horizontal win for player X. It follows these steps:
1. Constructs a CaroGame withdefault parameters (15x15 board, X starting)
2. Plays exactly9moves in a predefined pattern
3. Prints a single line showing the final(game) statu s
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    Thisfunctionperforms the following:
      - Createsaplayablenamegineinstance
       - Playsnine predefinedmoves in a way that results in a horizontal win for X
       - Pri n tsingle line indicating the final gam e statu s
    
    Return s:
        Th efin alstat us of the ga me (shouldbe ' X_W ON')
    """
    game = CaroGame()
    
    # Predefined canonical sequence that results in X win
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6), 
        (7, 7), (6, 7), (7, 8), (6, 8), 
        (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status()}")
    return game.status()


if __name__ == "__main__":
    run_demo()
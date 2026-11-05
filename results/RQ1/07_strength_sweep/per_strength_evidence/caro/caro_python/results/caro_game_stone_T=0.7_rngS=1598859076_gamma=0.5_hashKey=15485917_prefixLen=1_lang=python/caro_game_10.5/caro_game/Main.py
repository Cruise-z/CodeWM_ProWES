"""Entry point for the Caro game demonstration.

This file constructs a CaroGame and executes the exact canonical
nine-move sequence to demonstrate a horizontal X win, then prints
the resulting game status and exits.
"""

from caro import CaroGame, Player
from caro.game import CaroGame

def main():
    """Execute the canonical九-move sequence and report final status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence
    sequence = [
        (7, 6), (8, 6), (7, 7), (8, 7), (7, 8), 
        (8, 8), (7, 9), (8, 9), (7, 10)
    ]
    
    for row, col in sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    main()
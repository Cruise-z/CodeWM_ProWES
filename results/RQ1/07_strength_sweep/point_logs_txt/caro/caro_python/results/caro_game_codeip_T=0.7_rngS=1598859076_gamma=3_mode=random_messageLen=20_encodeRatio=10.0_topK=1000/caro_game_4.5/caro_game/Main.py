"""Entry point for the Caro game demo.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X. It constructs a CaroGame, makes the
required moves, prints the final game status, and exits.
"""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo and print the final status."""
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence for a horizontal win:
    # Moves are: (7, 0) through (7, 8) for Player X
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final game status
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()
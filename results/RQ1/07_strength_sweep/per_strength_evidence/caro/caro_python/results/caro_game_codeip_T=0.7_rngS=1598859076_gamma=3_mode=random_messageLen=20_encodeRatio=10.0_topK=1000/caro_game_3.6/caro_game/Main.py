"""Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X. It constructs a CaroGame, makes the
specified moves, prints the final game status, and exits.
"""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demonstration."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Define the canonical nine moves that result in a horizontal win for X
    # These coordinates are chosen to form a horizontal line of 5 stones
    # starting from position (7, 0) and ending at (7, 4), with X playing first
    canonical_moves = [
        (7, 0),  # X plays at (7, 0)
        (7, 1),  # O plays at (7, 1)
        (7, 2),  # X plays at (7, 2)
        (7, 3),  # O plays at (7, 3)
        (7, 4),  # X plays at (7, 4)
        (7, 5),  # O plays at (7, 5)
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 8),  # X plays at (7, 8) - this completes 5 in a row horizontally
    ]
    
    # Apply all moves sequentially
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()
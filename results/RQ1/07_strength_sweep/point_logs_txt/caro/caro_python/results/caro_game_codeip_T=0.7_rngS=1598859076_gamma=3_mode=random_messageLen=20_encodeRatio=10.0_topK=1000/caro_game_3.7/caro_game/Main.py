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
    # starting from the middle of the board
    canonical_moves = [
        (7, 6),  # X places at (7,6)
        (7, 7),  # O places at (7,7)
        (7, 5),  # X places at (7,5)
        (7, 8),  # O places at (7,8)
        (7, 4),  # X places at (7,4)
        (7, 9),  # O places at (7,9)
        (7, 3),  # X places at (7,3)
        (7, 10), # O places at (7,10)
        (7, 2),  # X places at (7,2) - wins here with horizontal line of 5
    ]
    
    # Execute the canonical moves sequentially
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Print the final game status to stdout
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()
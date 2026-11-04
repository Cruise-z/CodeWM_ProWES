"""Entry point for the Caro game demo.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X. It constructs a CaroGame, makes the
required moves, prints the final game status, and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo and print the final result."""
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # These coordinates create a horizontal line of 5 stones for Player X
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # Player X horizontal line
        (6, 5), (6, 6), (6, 7), (6, 8),          # Player O counterplay
    ]
    
    # Make the moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()
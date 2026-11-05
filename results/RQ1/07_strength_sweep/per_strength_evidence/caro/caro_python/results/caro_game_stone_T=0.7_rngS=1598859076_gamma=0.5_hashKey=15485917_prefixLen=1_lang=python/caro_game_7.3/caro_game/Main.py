"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default parameters, executes exactly nine
canonical moves, and then prints the final game status before exiting.
"""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical nine-move sequence and print game status."""
    # Initialize game with default 15x15 board and Player.X starting
    game = CaroGame()
    
    # Execute canonical nine-move sequence
    # Horizontal winning move: (7, 0) through (7, 4) for Player.X
    canonical_moves = [
        (7, 0),  # Player X
        (6, 0),  # Player O
        (7, 1),  # Player X
        (6, 1),  # Player O
        (7, 2),  # Player X
        (6, 2),  # Player O
        (7, 3),  # Player X
        (6, 3),  # Player O
        (7, 4)   # Player X - wins here
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()
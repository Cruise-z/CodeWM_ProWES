"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This file implements the entry point for the Caro game demonstration.
It constructs a CaroGame with default parameters, executes exactly nine moves
as defined by the canonical sequence, and outputs the final game status.
"""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical nine-move sequence and print game status."""
    # Initialize game with default parameters (15x15 board, X as first player)
    game = CaroGame()
    
    # Execute canonical九-move sequence
    # Horizontal winning move: (1, 0) through (1, 4) for player X
    canonical_moves = [
        (1, 0),  # Player X
        (0, 0),  # Player O  
        (1, 1),  # Player X
        (0, 1),  # Player O
        (1, 2),  # Player X
        (0, 2),  # Player O
        (1, 3),  # Player X
        (0, 3),  # Player O
        (1, 4),  # Player X - Win condition (5 stones in a horizontal line)  
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Print the final status once and exit
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()
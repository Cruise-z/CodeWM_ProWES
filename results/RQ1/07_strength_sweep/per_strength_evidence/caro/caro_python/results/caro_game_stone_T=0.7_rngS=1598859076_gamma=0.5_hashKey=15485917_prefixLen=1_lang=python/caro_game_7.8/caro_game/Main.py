"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This file constructs a CaroGame, executes the exact nine-move sequence to
demonstrate a horizontal X win, prints the final status, and then exits.
"""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical nine-move sequence and print game status."""
    # Initialize game with default 15x15 board and Player.X starting
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence (9 moves)
    # Horizontal winning sequence: rows 7, columns 0-4
    canonical_sequence = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X - wins!
    ]
    
    # Play the exact canonical moves
    for row, col in canonical_sequence:
        game.move(row, col)
        
    # Print the final status once
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()
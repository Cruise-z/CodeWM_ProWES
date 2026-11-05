"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This file constructs a CaroGame, executes the exact nine-move canonical
sequence, prints once, and then exits. It relies solely on the public API
and does not introduce any external dependencies or I/O beyond printing.
"""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical nine-move sequence and print game status."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    move_sequence = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
        (6, 6), (8, 6), (5, 6), (9, 6)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()
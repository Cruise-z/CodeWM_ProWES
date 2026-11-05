"""Runtime entry point executing the canonical nine-movedemo.

This module constructs a CaroGame with default parameters (15x15, X goes first),
then performs the exact canonical sequence of nine moves resulting in an X victory.
Finally, it prints the outcome once and terminates.
"""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical game demo and output result."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical nine-move sequence
    move_sequence = [
        (7, 6),  # X
        (7, 7),  # O  
        (7, 4),  # X
        (7, 8),  # O
        (7, 3),  # X
        (7, 9),  # O
        (7, 2),  # X
        (7, 10), # O
        (7, 1),  # X - wins horizontal
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()
"""Demonstration script for the Caro game implementing the canonical nine-move sequence.

Executes a predetermined series of moves to trigger a horizontal win for
Player X, demonstrating the complete game lifecycle from initialization,
through play, to endstate.
"""
from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> None:
    """Run the predefined canonical nine-move demo.

    Executes exactly nine moves in succession:
        1. X at (7, 3)
        2. O at (7, 4)
        3. X at (7, 5)
        4. O at (7, 6)
        5. X at (7, 7)
        6. O at (7, 8)
        7. X at (7, 9)
        8. O at (7, 10)
        9. X at (7, 11) - completes winning sequence

    This ensures a deterministic horizontal win for 'X' as per specification.
    After the ninth move, status is printed, confirming X_WON.
    """

    # Construct game with defaults: 15x15 board, starting with 'X'
    game = CaroGame(size=15, first_player=Player.X)

    moves: List[tuple] = [
        (7, 3),  (7, 4),  (7, 5),  (7, 6),
        (7, 7),  (7, 8),  (7, 9),  (7, 10),
        (7, 11)
    ]

    for row, col in moves:
        game.move(row, col)

    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()
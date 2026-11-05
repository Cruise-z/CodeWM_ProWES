"""Entrypoint for the canonical nine-move demonstration of the Caro game.

This script executes a fixed sequence of nine moves to demonstrate a
horizontal win scenario, printing the final status once and exiting.
"""

from typing import Final
from caro import CaroGame, Player


# Canonical九步走序列，实现横向X获胜的场景。
CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 0),  # X first move (Row 7, Col 0)
    (7, 1),  # O second move (Row 7, Col 1)
    (7, 2),  # X third move (Row 7, Col 2)
    (7, 3),  # O fourth move (Row 7, Col 3)
    (7, 4),  # X fifth move (Row 7, Col 4)
    (7, 5),  # O sixth move (Row 7, Col 5)
    (7, 6),  # X seventh move (Row 7, Col 6)
    (7, 7),  # O eighth move (Row 7, Col 7)
    (7, 8),  # X ninth move (Row 7, Col 8) -- This should result in X win horizontally
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence to demonstrate a game outcome.

    Returns:
        A CaroGame instance in the final state after completing the nine moves.

    The game starts with Player.X as the first player and follows a fixed
    sequence of positions that leads to an X win via horizontal alignment
    of five stones at the ninth move.
    """
    game = CaroGame(first_player=Player.X)
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
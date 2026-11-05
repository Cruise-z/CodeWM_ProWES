"""Entrypoint for the canonical Caro game demo.

This script demonstrates the standard nine-move sequence leading to
an X win in horizontal formation, printing the final status once and exiting.
"""

from typing import Final
from caro import CaroGame, Player


# Canonical九步走序列，形成水平五子连珠胜局
_CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 7),  # X 第一步
    (7, 6),  # O
    (7, 8),  # X 第三步
    (7, 5),  # O
    (7, 9),  # X 第五步
    (7, 4),  # O
    (7, 10), # X 第七步
    (7, 3),  # O
    (7, 11)  # X 第九步 - 水平五子连珠胜局
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    Returns:
        A CaroGame instance in X_WIN state after exactly nine moves.
    """
    game = CaroGame(first_player=Player.X)
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
"""Entrypoint for the canonical Caro game demo.

This script executes the exact nine-move sequence to demonstrate
a horizontal win, printing the final status once and exiting.
"""

from typing import Final
from caro import CaroGame, Player


# Canonical九步走序列，实现横向X获胜
_CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 0),  # X 第一步
    (8, 0),  # O 第二步
    (7, 1),  # X 第三步
    (8, 1),  # O 第四步
    (7, 2),  # X 第五步
    (8, 2),  # O 第六步
    (7, 3),  # X 第七步
    (8, 3),  # O 第八步
    (7, 4),  # X 第九步，形成五子连珠，获胜
]


def run_demo() -> None:
    """Execute the canonical nine-move sequence and print the final status."""
    game = CaroGame(first_player=Player.X)
    
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()
"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player


# Canonical九步走序列，实现横向X获胜
_CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 7),  # X 第一步
    (7, 6),  # O 第二步
    (7, 8),  # X 第三步
    (7, 5),  # O 第四步
    (7, 9),  # X 第五步
    (7, 4),  # O 第六步
    (7, 10), # X 第七步
    (7, 3),  # O 第八步
    (7, 11), # X 第九步，形成五子连珠，获胜
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        A CaroGame instance in X_WON status after exactly nine moves.
    """
    game = CaroGame(first_player=Player.X)
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player


# Canonical九步走序列，横线连五获胜（从左到右）
_CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 0),  # 玩家X第一步 (行7 列0)
    (7, 1),  # 玩家O第二步 (行7 列1)
    (7, 2),  # 玩家X第三步 (行7 列2)
    (7, 3),  # 玩家O第四步 (行7 列3)
    (7, 4),  # 玩家X第五步 (行7 列4)
    (7, 5),  # 玩家O第六步 (行7 列5)
    (7, 6),  # 玩家X第七步 (行7 列6)
    (7, 7),  # 玩家O第八步 (行7 列7)
    (7, 8),  # 玩家X第九步 (行7 列8) 应该获胜
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence."""
    game = CaroGame(first_player=Player.X)
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status

# Canonical nine-move sequence to achieve a horizontal X win
_CANONICAL_MOVES: List[tuple[int, int]] = [
    (7, 6),  # X places first stone
    (7, 7),  # O places second stone
    (7, 5),  # X places third stone
    (7, 8),  # O places fourth stone
    (7, 4),  # X places fifth stone
    (7, 9),  # O places sixth stone
    (7, 3),  # X places seventh stone
    (7, 10), # O places eighth stone
    (7, 2),  # X places ninth stone - achieves horizontal win
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final game state after executing the sequence.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
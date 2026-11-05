"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status

# Canonical nine-move sequence to achieve a horizontal win for Player X
_CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 6),  # X first
    (7, 7),  # O second
    (7, 5),  # X third
    (7, 8),  # O fourth
    (7, 4),  # X fifth
    (7, 9),  # O sixth
    (7, 3),  # X seventh
    (7, 10),  # O eighth
    (7, 2),  # X ninth - Should cause horizontal win
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence.

    Returns:
        The final CaroGame state after the demo.
    """
    game = CaroGame(first_player=Player.X)
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)

    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")
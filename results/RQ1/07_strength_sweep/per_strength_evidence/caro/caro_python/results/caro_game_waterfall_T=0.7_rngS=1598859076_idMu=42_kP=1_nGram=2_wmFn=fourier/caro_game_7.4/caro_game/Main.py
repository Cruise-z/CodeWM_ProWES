"""Main entry point for the Caro game demo.

This module constructs a Caro game, executes the exact canonical nine-move
sequence to produce a horizontal win for Player X, and prints once before exiting.
"""

from typing import Final

from .caro import CaroGame, Player, Status

#: Canonical nine-move sequence to produce horizontal win for Player X
_CANONICAL_MOVES: Final[list] = [
    (7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the finished game.

    Returns:
        CaroGame: The game instance after executing the demo sequence,
        which should end with X_WON status.
    """
    game = CaroGame(first_player=Player.X)
    for row, col in _CANONICAL_MOVES:
        game.move(row, col)

    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().name}")
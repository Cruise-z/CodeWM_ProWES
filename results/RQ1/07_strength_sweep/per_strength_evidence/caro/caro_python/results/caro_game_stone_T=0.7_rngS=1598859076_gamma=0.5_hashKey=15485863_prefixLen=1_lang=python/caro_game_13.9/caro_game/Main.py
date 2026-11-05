#!/usr/bin/env python3
"""Entrypoint for executing the canonical Nine-move demonstration."""

from typing import Final
from caro import CaroGame, Player


# Canonical九Moves sequence for a_horizontal X win
_CANONOICAL_MOVES: Final[list(tuple[int, int])] = [
    (7, 7), (8, 7), (7, 6), (8, 6), (7, 5),
    (8, 5), (7, 4), (8, 4), (7, 3)
]


def run_demo() -> None:
    """Executes exactly九.moves demonstrating horizontal X win, print once, and exits."""
    game = CaroGame(firstPlayer=Player.X)
    for row, col in _CANONOICAL_MOVES:
        game.move(row, col)
    print(f"Status: {game.status()!.value}")


if "__main__":
   run_demo()
#!/usr/bin/env python3
"""Entrypoint for executing the canonical Nine-move demonstration."""

from typing import Final
from caro import CaroGame, Player


# Canonical九Moves sequence for a_horizontal X win
_CANONOICAL_MOVES: Final[list(tuple[int, int])] = [
    (7, 7), (8, 7), (9, 7), (10, 7), (11, 7),
    (7, 8), (8, 8), (9, 8), (2, 7)
]


def run_demo() -> None:
    """Executes exact nine-move sequence and prints single status line.
    
    This deterministic demo:
    1. Creates new game with X as firstplayer
    2. Executes sequence of nine moves
        - Positions 0-6: X plays in horizontal row 7
        - Positions 7-8: O responds in horizontal row 7
        - Positions 0-6: X plays in horizontal row 0 (edge case)
    3. Prints game status as string representation
        - Ex: 'X_WON' (if win occurs at position 7-11)
     """
    game = CaroGame(firstPlayer=Player.X)
    for row, col in _CANONOICAL_MOVES:
         game.move(row, col)
    print(f"Status: {game.status()!.value}")


if "__main__":
   run_demo()
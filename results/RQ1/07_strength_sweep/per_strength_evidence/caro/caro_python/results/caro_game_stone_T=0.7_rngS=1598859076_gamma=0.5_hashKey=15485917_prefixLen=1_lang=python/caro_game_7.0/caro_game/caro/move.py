"""Immutable move representation for the Caro game.

This module defines the Move data structure used to track moves
made during gameplay. Each move records the coordinates and player
who made the move.
"""

from typing import Final
from dataclasses import dataclass

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by the coordinates (row, col) where a player
    placed their stone. It's an immutable record that's added to
    the game's history after each successful move.
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]
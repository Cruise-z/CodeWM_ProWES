"""Immutable record for storing move history in the Caro game."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is defined by its coordinates (row, col) and the player who made it.
    This is an immutable data class suitable for storing in game history.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made this move."""
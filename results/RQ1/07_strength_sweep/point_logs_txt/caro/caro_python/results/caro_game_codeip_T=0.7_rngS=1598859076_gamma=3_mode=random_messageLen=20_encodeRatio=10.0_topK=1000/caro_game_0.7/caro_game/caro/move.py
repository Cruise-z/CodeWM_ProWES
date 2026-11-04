"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This is an immutable record intended for history tracking.
    """

    row: int
    col: int
    player: Player
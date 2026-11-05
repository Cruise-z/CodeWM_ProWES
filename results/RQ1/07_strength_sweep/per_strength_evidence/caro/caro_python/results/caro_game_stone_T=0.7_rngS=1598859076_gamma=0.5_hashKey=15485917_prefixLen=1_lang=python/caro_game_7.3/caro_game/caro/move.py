"""Immutable move records for tracking game history.

This module defines the Move dataclass that captures the essential
information of a single move in the Caro game, including the
coordinates and the player who made the move.
"""

from __dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by the coordinates where the stone was placed
    and the player who made the move. It is an immutable record used for
    history tracking and analysis.
    """

    row: Final[int]
    """The row index where the stone was placed."""

    col: Final[int]
    """The column index where the stone was placed."""

    player: Final[Player]
    """The player who made the move."""
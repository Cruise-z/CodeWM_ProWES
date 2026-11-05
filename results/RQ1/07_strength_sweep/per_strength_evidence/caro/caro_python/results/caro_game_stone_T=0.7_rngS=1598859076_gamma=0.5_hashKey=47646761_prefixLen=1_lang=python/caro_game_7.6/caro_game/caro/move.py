"""
Immutable record representing a completed move in a Caro game.

A Move object encapsulates the row, column, and player associated
with a single played stone on the board. It serves as a durable
history record for replaying or reviewing game events.
"""

from dataclasses import dataclass
from.caro.types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single completed move in a Caro game.

    This immutable class stores all relevant information about where
    and by whom a stone was placed. It is intended for use in
    maintaining a history of the game.
    """

    row: int
    """
    The zero-based row index of the board where this move occurred.
    """

    col: int
    """
    The zero-based column index of the board where this move occurred.
    """

    player: Player
    """
    The player who played the stone at (row, col).
    """
"""
Immutable record representing a move in the Caro game.

This module defines the Move dataclass which is used to record
each move made during a Caro game session. Each move contains
the coordinates where the player placed their stone and which
player made the move.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single move in the Caro game.

    A move consists of the row and column coordinates where a player
    placed their stone, along with the player who made the move.
    This class is immutable, ensuring that once a move is recorded,
    its properties cannot be changed.
    """

    row: int
    """
    The row coordinate where the stone was placed.
    """

    col: int
    """
    The column coordinate where the stone was placed.
    """

    player: "Player"
    """
    The player who made this move.
    """
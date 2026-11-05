"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move made in the Caro game.

    Attributes:
        row: The row coordinate of the move.
        col: The column coordinate of the move.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player
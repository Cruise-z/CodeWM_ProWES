"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import Tuple

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move records the position where a player placed their stone,
    along with which player made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that row and column are non-negative."""
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")
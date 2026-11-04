"""Data structure for representing a move in the Caro game."""

from dataclasses import dataclass
from typing import cast

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move made by a player at a specific location."""

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the player is not None."""
        if self.player is None:
            raise ValueError("Player cannot be None")
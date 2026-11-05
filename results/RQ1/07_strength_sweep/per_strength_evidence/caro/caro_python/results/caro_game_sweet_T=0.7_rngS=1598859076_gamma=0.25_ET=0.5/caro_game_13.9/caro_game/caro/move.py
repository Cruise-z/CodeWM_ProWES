"""Immutablemove record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a completed move in the Caro game.

    Attributes:
        row: TheRow index of the move (0-based).
        col: The column index of the move (0-based).
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the player is of the correct type."""
        if not isinstance(self.player, Player):
            raise TypeError("player must be a Player enum constant")
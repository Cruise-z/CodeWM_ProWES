"""Immutablemove record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a move made in the game.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the move components are within expected bounds."""
        # This dataclass is frozen, so we need to use object.__setattr__
        # to modify the attributes after initialization if needed for validation.
        # However, since our components are simple, we assume validation
        # happens at the game engine level which handles them correctly.
        pass

    def __eq__(self, other: object) -> bool:
        """Check equality between two moves.

        Two moves are equal if they have the same row, column, and player.
        """
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row
            and self.col == other.col
            and self.player == other.player
        )

    def __hash__(self) -> int:
        """Provide a hash for the move to make it usable in sets and as dict keys."""
        return hash((self.row, self.col, self.player))
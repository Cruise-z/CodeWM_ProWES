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
        # happens at the game engine level which handles them.

    def __eq__(self, other: object) -> bool:
        """Check equality against another Move or compatible tuple."""
        if isinstance(other, Move):
            return (
                self.row == other.row
                and self.col == other.col
                and self.player == other.player
            )
        if isinstance(other, tuple) and len(other) == 3:
            return self.row == other[0] and self.col == other[1] and self.player == other[2]
        return False

    def __hash__(self) -> int:
        """Provide a hash for the Move instance."""
        return hash((self.row, self.col, self.player))

    @classmethod
    def from_tuple(cls, move_tuple: tuple[int, int, Player]) -> Self:
        """Create a Move instance from a tuple of (row, col, player).

        Args:
            move_tuple: A tuple containing (row, col, player).

        Returns:
            A new Move instance.
        """
        return cls(*move_tuple)
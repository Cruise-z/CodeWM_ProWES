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
        # to modify after initialization if needed, but validation here helps
        # with static analysis tools
        if not isinstance(self.row, int):
            raise TypeError("row must be an integer")
        if not isinstance(self.col, int):
            raise TypeError("col must be an integer")
        if not isinstance(self.player, Player):
            raise TypeError("player must be a Player enum")


    def __eq__(self, other: object) -> bool:
        """Check equality against another Move or compatible tuple."""
        if not isinstance(other, Move):
            # Allow comparison with tuples in the form (row, col, player)
            if isinstance(other, tuple) and len(other) == 3:
                return (self.row, self.col, self.player) == other
            return False
        return self.row == other.row and self.col == other.col and self.player == other.player


    def __hash__(self) -> int:
        """Provide a hash for use in sets and as dict keys."""
        return hash((self.row, self.col, self.player))


    def __repr__(self) -> str:
        """Provide a string representation of the move."""
        return f"Move(row={self.row}, col={self.col}, player={self.player.name})"


    def to_tuple(self) -> tuple[int, int, Player]:
        """Convert move to a tuple of (row, col, player).

        Returns:
            A tuple of all properties for the move.
        """
        return (self.row, self.col, self.player)


    @classmethod
    def from_tuple(cls, move_tuple: tuple[int, int, Player]) -> Self:
        """Create a new Move instance from a tuple.

        Args:
            move_tuple: A tuple of (row, col, player).

        Returns:
            A new Move instance created from the tuple.
        """
        return cls(*move_tuple)
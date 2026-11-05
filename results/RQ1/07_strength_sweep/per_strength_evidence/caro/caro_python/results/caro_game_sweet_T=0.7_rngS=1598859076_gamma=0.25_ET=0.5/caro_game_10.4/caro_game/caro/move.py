"""Immutablemove record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a completed move.

    Attributes:
        row: The row index of the move.
        col: The column index of the move.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the move components are within expected ranges."""
        if not isinstance(self.row, int) or not isinstance(self.col, int):
            raise TypeError("Row and column must be integers.")
        if not isinstance(self.player, Player):
            raise TypeError("Player must be a Player enum constant.") 

    def __repr__(self) -> str:
        """Provide a string representation for debugging."""
        return f"Move(row={self.row}, col={self.col}, player={self.player})"

    def __eq__(self, other: object) -> bool:
        """Check equality against another move."""
        if not isinstance(other, Move):
            return False
        return (
            self.row == other.row 
            and self.col == other.col 
            and self.player == other.player
        )
    
    def __hash__(self) -> int:
        """Create a hash for use in sets and as dict keys."""
        return hash((self.row, self.col, self.player))
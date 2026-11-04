"""Immutable move record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    A move consists of a row, column, and the player who made the move.
    This is an immutable record intended for history tracking.
    """

    row: int
    """The row index where the move was made."""

    col: int
    """The column index where the move was made."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate that the move has valid row and column coordinates."""
        # Note: Validation could be added here if needed,
        # but currently assumes valid inputs from the game engine.
        pass

    @classmethod
    def create(cls, row: int, col: int, player: Player) -> Self:
        """Create a new Move instance.

        Args:
            row: The row index of the move.
            col: The column index of the move.
            player: The player who made the move.

        Returns:
            A new Move instance.
        """
        return cls(row=row, col=col, player=player)
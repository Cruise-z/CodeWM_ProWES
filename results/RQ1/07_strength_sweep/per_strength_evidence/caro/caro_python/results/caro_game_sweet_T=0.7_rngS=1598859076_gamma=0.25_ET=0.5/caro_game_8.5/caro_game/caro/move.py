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
        # However, since our components are simple, we assume validation will come
        # from the game engine or calling code rather than within this class.

    @classmethod
    def _construct(cls, row: int, col: int, player: Player) -> Self:
        """Construct a new Move instance (internal use only).

        Args:
            row: The row index where the move was made.
            col: The column index where the move was made.
            player: The player who made the move.

        Returns:
            A new Move instance.
        """
        # This might seem redundant now, but keeping it for potential future extension
        # or in case direct instantiation needs to differ from the public constructor.
        return cls(row=row, col=col, player=player)
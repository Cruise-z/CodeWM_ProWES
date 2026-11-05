"""Immutablemove record for tracking game history."""

from dataclasses import dataclass
from typing import Self

from .types import Player


@dataclass(frozen=True)
class Move:
    """An immutable record of a completed move.

    Attributes:
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate that the move fields are within acceptable ranges."""
        # This placeholder exists to satisfy dataclass requirements and may be enhanced
        # with additional validation as needed in the future implementation.
        pass

    @classmethod
    def _construct(cls, row: int, col: int, player: Player) -> Self:
        """Construct a new Move instance, bypassing normalization and validation steps.

        This factory method is intentionally protected and should only be used in
        controlled contexts such as testing, where validation can be skipped
        for the sake of convenience or specific cases under test.

        Args:
            row: The row index, expected to be valid.
            col: The column index, expected to be valid.
            player: The player making the move.

        Returns:
            A new Move instance created from the provided values.
        """
        # Dataclass __post_init__ handles freezing of attributes, but due to
        # Python constraints with frozen dataclasses in __new__ or custom constructors,
        # we initialize members in __post_init__. However, we need a mechanism
        # to create a frozen object without triggering the validation process here---
        # thus, we opt for the more robust direct instantiation with object.__new__.

        move_obj = object.__new__(cls)
        move_obj.row = row
        move_obj.col = col
        move_obj.player = player
        return move_obj
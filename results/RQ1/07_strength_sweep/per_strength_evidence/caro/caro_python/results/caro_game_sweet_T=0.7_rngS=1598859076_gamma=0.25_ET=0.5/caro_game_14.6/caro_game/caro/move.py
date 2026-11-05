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
            raise TypeError("player must be a Player enum constant.") 

    @classmethod
    def _construct(cls, row: int, col: int, player: Player) -> Self:
        """Construct a new Move instance directly.

        This factory method bypasses the validation performed by __post_init__
        and should only be used internally when the arguments are assured of correct.
        
        Args:
            row: The row index of the move.
            col: The column index of the move.
            player: The player who made the move.

        Returns:
            A new Move instance.
        """
        # This assignment approach circumvents the frozen dataclass restrictions
        # to allow internal construction without triggering the validation.
        move = cls.__new__(cls)
        move.row = row
        move.col = col
        move.player = player
        return move
"""Immutable record for tracking moves in the Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in the Caro game.

    Attributes:
        row: The row coordinate where the move was made.
        col: The column coordinate where the move was made.
        player: The player who made the move.
    """

    row: int
    col: int
    player: "Player"
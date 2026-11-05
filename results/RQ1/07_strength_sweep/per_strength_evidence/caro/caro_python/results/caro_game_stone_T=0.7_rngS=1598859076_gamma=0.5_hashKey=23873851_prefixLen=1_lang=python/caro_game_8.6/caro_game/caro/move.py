"""Immutable record for tracking moves in a Caro game."""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


@dataclass(frozen=True)
class Move:
    """Represents a move in a Caro game.

    Attributes:
        row: The row coordinate where the move was played.
        col: The column coordinate where the move was played.
        player: The player who made the move.
    """

    row: int
    col: int
    player: 'Player'
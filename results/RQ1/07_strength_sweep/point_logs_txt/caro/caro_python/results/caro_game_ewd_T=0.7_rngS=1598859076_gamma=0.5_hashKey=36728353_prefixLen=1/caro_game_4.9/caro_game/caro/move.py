"""Immutable record class representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move made in the Caro game.

    Stores the position where a player placed their stone along with the player
    who made the move. This is used for tracking game history.
    """

    row: Final[int]
    """The row coordinate where the move was made."""

    col: Final[int]
    """The column coordinate where the move was made."""

    player: Final[Player]
    """The player who made the move."""
"""Immutable data class representing a move in the Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    A move is characterized by:
    - row: the row coordinate where the move was made
    - col: the column coordinate where the move was made
    - player: the player who made the move
    """

    row: Final[int]
    col: Final[int]
    player: Final[Player]
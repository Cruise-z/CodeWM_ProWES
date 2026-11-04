"""Immutable record class representing a move in a Caro game."""

from dataclasses import dataclass
from typing import Final

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a move made in a Caro game.

    A move is characterized by the row, column, and player who made it.
    This class is designed to be immutable and hashable, making it suitable
    for use in sets, dictionaries, and as part of game history.
    """

    row: Final[int]
    """The row coordinate of the move."""
    
    col: Final[int]
    """The column coordinate of the move."""
    
    player: Final[Player]
    """The player who made the move."""
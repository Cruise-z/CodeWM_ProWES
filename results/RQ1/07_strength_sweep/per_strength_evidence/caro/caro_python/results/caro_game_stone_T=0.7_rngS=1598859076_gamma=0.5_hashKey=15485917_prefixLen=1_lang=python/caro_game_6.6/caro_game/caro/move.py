"""Immutable move record for tracking game moves."""

from dataclasses import dataclass
from typing import Literal
from .types import Player


@dataclass(frozen=True)
class Move:
    """Represents a single move in the Caro game.

    This immutable class stores the coordinates of a move along with the
    player who made it. It is used to build the game's move history.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made the move."""
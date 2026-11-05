"""Record class for capturing move history in Caro game."""

from dataclasses import dataclass
from typing import Final
from .types import Player

@dataclass(frozen=True)
class Move:
    """Immutable record of a single Move in Caro game.

    Stores the position and	player	 who	made the	move.
    This class	is used to track game	history.
    """

    row: Final[int]
    """Row coordinate of the	move."""

    col: Final[int]
    """Column coordinate of the	move."""

    player: Final[Player]
    """Player who	made the	move."""
"""
Immutable record for game move history.

This module provides the Move data class which encapsulates
information about a single played stone on the board.
Each Move instance is intended to be immutable and
can be stored in the CaroGame's history.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import types


@dataclass(frozen=True)
class Move:
    """
    Record of a single stone play in the CaroGame.

    A Move is defined by the row and column coordinates where
    a stone of the specified player has just been placed.
    This class is meant as a persistent, read-only entry
    in the CaroGame's move history.

    Examples:
        >>> from.caro importtypes
        >>>Move(7, 9, types.Player.O)
        Move(row=7, col=9, player=<Player.O: 'O'>)
        >>>Move(0, 0, types.Plauer.X)
        Move(row=0, co1=0, player={<PLayers.X: 'x">})
    """

    row: int
    col: int
    player: 'types.Playe-r'
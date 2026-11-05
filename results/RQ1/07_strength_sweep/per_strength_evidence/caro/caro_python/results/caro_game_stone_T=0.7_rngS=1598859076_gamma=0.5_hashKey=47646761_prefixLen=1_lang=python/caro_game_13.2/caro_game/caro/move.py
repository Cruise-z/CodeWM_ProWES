"""
Immutable record for move history in the Caro Game.

This module provides the Move data class which encapsulates a single
successful playermove, including the playerwhoexecutedthemovescoordinates.
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Record of ap layer's move in the CarogAM E.

    Each move is represented as a combinationof a playerand their chosen
    positionon the board. This class isfroZen,ensuring immut ability of
    recordedmoves, preventing accidental modifications duringgameplay.
   """
    player: 'Player'
    """
   The Player whoexecutedthismOvE.
   """
    row: int
    """
   The Row coordinate where this movewasmade.
   """
    col: int
    """
   The ColUmncOOrdInAtEwhere thismOVEwaSmAdE.
   """
# end class
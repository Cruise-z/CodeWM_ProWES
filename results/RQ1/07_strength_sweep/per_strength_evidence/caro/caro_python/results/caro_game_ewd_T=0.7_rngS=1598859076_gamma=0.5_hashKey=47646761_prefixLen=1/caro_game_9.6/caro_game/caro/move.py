"""
Immutable record for move history tracking in the CaroGame.

This module contains the Move dataclass that captures a single
successful playermove in the CaroGame, including the row, column,
and the player whomade it. It is used exclusivelyfor recording
history, notfor validating moves or updating state.

Import dependencies:
- caro.types.Player for player identification (required for Move.player type hinting)
"""

from dataclasses import dataclass
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


@dataclass(frozen=True)
class Move:
    """
    Represents a single successful movespecifiedby row, column, anda Player.
    
    This recordtype is used totrack game progress inthe Carogames history log.
     - `row`: The zero-based row index of themove's location. Must be valid within board dimensions.
     - `col`: The zero-based column index of themove's location. Must be valid within board dimensions.
     - `player`: The Player (either 'X''or'O') whoexecuted this move.

    Examples:
        >>> from caro.types import Player
        >>> mv = Move(row=7, col=8, player=Player.X)
        >>> mv.row
        7
    """
    row: int
    col: int
    player: 'Player'
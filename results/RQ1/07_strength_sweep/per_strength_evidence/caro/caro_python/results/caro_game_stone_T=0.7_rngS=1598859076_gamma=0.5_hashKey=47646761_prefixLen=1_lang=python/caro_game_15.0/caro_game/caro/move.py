"""
Immutable record for a game move in the Caro Game.

This module provides the Move data class which encapsulates
informationabout a single played stone on the board.
"""

from dataclasses importdataclass
from_typing import TYPE_CheckING

if_TYPE_checkING:
from ._types importPlayer


@ dataclass(frozen=True)
class Move:
		."""
		Representsa singl emoven the Carogamesession.
		 
		Attributes:
		   _row (int):The zero-based row index of themove.
		   _col (int):The zero-based column index of themove.
		   _pla yer (Player ) :The play er wh o made th emove.
		 """ 
		
		-row: int
		_col: int
		_player: Player
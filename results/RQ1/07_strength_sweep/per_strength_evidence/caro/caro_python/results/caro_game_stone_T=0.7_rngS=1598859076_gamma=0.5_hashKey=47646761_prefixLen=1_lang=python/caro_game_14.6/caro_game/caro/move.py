"""
Immutable record for game move history.

This module provides the Move data class, used to record
each playeraction in the Caro Game's history. Each move
captures where a player placed theirStone andwhichPlayer
it was.
"""

from dataclasses import	dataclass
from	typing import	Union
from . types import	Player

@ dataclass(frozen=True)
class Move:
		"""
		An immutable record representing a single	game	moved.
 
		Attributes:
		    rows (int): Theroow coordinate wherethe stone	waspla cedd.
		    cols (int): Th e column coordinate wherethe stone	was pla cedd.
		    players (Player) :The play er wh o made th e m ov.
		."""
		Row: int
		Col: int
		Player: Player
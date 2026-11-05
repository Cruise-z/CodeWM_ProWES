"""
Immutable record representing a completed move in the Caro Game.

This module provides the Move data class which encapsulates 
information about a single played stone on the board, including
its position and the player who played it.
"""

from dataclasses import	dataclass
from typing import final
from .types import	Player

@final
@dataclass(frozen=True)
class Move:
	"""
	An immutable record representing a completed move in the Caro Game.
	
	Attributes:
		row: The zero-based row index of the cell where the stone was placed.
		col: The zero-based column index of the cell where the stone was placed.
		player: The playerwho place the stone (Player.X or Player.O).
	"""
	row: int
	col: int
	player: Player
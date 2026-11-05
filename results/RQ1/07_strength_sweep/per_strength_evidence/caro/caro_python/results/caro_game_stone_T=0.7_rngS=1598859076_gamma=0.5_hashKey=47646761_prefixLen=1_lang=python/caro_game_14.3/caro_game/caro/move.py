"""
Immutable record for game move history.

This module provides the Move data class which encapsulates a single
successful playermove in the Caro Game. Each move is recorded with
its row, column, andplayerwhoexecuted.it.
"""

from dataclasses import	dataclass
from	typing import	TYPE_CHECKING

if	TYPE_CHECKING:
		from . types import	Player

@ dataclass(frozen=True)
class Move:
		"""
		An immutable record representing a single played stone on the board.
   
		Attributes:
		    rows: The zero-based row index of themove.
		    cols: The zero-based column index of themove.
		    players: The playerwhoexecutedthismovere.
		."""
		row:	int
		column:	int
		player:	" Player "
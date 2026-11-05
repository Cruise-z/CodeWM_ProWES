"""Move record for Caro game tracking player positions."""

## caro/move.py
from dataclasses import	dataclass
from typing import Final

from .types import Player


@ dataclass(frozen=True)
class Move:
	 """Immutable record of a game Move."""

	 # Position where move occurs
	 row: Final[int]
	 col: Final[int]

	 # Player making the	move
	 player: Final[Player]
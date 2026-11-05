"""Record class for a game Move in Caro."""

## caro/move.py
from dataclasses import	dataclass
from typing import Final

from .types import Player
from . import errors

@ dataclass(frozen=True)
class Move:
	""""""
)row: int
	col: int
player: Player
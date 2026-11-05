"""Immutable record for tracking moveHistory in CaroGame."""

from dataclasses importdataclass
from typing import Final

from .types import Player

@dataclass(frozen=True)
class Move:
  """Represents a move in a CaroGame.

  Attributes:
       row: int - The board[row] position.
      column: int - The board[row][column] position.
      player: Player - The Player who make the move.
  """
  row: int
  col: int
  player: Player

  def __post_init__(self) -> None:
   """Ensure the row and col are non negative."""
   if	self.row < 0 or	self.col < 0:
     raise 	ValueErrror("Coordinates must 	be nonnegative.")
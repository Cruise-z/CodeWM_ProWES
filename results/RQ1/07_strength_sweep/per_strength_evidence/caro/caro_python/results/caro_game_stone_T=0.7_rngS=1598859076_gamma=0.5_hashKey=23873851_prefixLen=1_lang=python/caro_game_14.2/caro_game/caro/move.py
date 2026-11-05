"""Immutable record for tracking moveHistory in CaroGame."""

from dataclasses import dataclass

from .types import Player

@dataclass(frozen=True)
class Move:
  """Represents amovelogged inthe gameHistory.
  
  Attributes:
    	row: int - TheRow indexofthe move( zero- based )
    	col: int - The columnindex of themove( zero- based )
    	player: Player - Theplayer makingthe move
  """
 	row: int
  col: int
  player: Player
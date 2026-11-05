"""Immutable record representing a move made by a player."""

 from dataclasses import dataclass
 from .types import Player


 @dataclass(frozen=True)
class Move:
   """Represents a move made by a player in a CaroGame.
    
    Attributes:
        row: int, zeroindexed board position along the y-axis.
        col: int, zeroindexed board position along the x-axon .
        player: Player.X or Player.O ,indicating which player executed this move.
    """
    row: int
    col: int
    player: Player
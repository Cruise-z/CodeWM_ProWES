"""Move record for Caro game history.

Each move is recorded as an immutable tuple containing the row, column,
and player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a caro move.

    Stores the position where a player made a move and who made it.
    This data structure is suitable for history tracking and replay.
    """

    row: int
    """Row index (0-based) of the played position."""
    
    col: int
    """Column index (0-based) of the played position."""
    
    player: Player
    """Player who made the move."""
    
    def __post_init__(self) -> None:
        """Validate that the player is indeed a Player enumeration value."""
        if not isinstance(self.player, Player):
            raise ValueError(
                f'Player must be a Player enumeration value, received {type(self.player)}.')
            
    def __repr__(self) -> str:
        """Provide a detailed string representation for debugging."""
        return (f'Move(row={self.row!r}, col={self.col!r}, '
                f'player={self.player!r})')
        
    def __str__(self) -> str:
        """Provide a concise string representation."""
        return (f'Move(row={self.row}, col={self.col}, '
                f'player={self.player.value})')
        
# Ensure backward compatibility with older code that might directly use this class
__all__ = ['Move']
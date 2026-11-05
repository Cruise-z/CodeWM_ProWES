"""Record class for capturing move history in Caro game."""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in Caro game.

    Stores the position where a player made their move along with the player
    who made it. This information is recorded in the game's move history.
    """

    row: int
    """Row index (0-based) of the played position."""
    
    col: int
    """Column index (0-based) of the played position."""
    
    player: Player
    """ Player (either X or O) who made the move."""
    
    def __post_init__(self) -> None:
        """Validate that the player is indeed a Player enumeration value."""
        from .types import _validate_player_enum
        
        if not isinstance(self.player, Player):
            # Workaround for frozen dataclass
            object.__setattr__(self, 'player', 
                               self._validate_player_enum())
    
    def _validate_player_enum(self) -> Player:
        """Helper to validate and return the player (used in __post_init__)."""
        if not isinstance(self.player, Player):
            raise ValueError(
                f'Player must be a Player enumeration value, received {type(self.player)}.')
        return self.player
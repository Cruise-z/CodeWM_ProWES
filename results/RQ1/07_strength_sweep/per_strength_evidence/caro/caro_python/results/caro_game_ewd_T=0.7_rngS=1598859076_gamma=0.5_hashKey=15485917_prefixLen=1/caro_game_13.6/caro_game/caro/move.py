from typing import Tuple
from .types import Player

# Using dataclass to ensure immutable record structure with frozen True
from dataclasses import dataclass

@dataclass(frozen=True)
class Move:
    """
    Represents a single move made by a player at a specific location on the board.
    
    This is an immutable record class used to capture the history
    of moves made during gameplay.
    
    Fields:
        row: The row index where the stone was placed (integer).
        col: The column index where the stone was placed (integer).
        player: The player ('X' or 'O') who made the move (Player enum).
        
        These fields are read-only as frozen data class prevents modifications after initialization.
        
        The values should be valid indices for the current board (within boundaries) 
         and consistent with board's state management requirements in the engine.
        
        Examples of valid usage in a GameEngine context include:
            - Tracking move history
            - Replay functionality
            - Undo mechanism (when we have a history stack)
            - Logging game sessions
    """
    row: int  #: The 0-indexed y-coordinate on the grid
    col: int  #: The 0-indexed y-coordinate on the grid
    player: Player  #: The Enum indicating whose move this is (Player X / Player O)\r\n
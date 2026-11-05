"""
Enumeration definitions for the Caro game.
These enums represent the core game states and player types.
"""

from enum import Enum

class Player(Enum):
    """Enumeration representing the two players in the game.
    
    Values:
        X: Represents the first player.
        O: Represents the second player.
    """
    X = "X"
    O = "O"

class Status(Enum):
    """Enumeration representing the various game states.
    
    Values:
        IN_PROGRESS: The game is ongoing.
        X_WON: The game has been won by player X.
        O_WON: The game has been won by player O.
        DRAW: The game has ended in a draw.
    """
    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"
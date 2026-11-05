"""
Enumeration types for the Caro Game.

Contains the Player and Status enumerated types that define possible
state values in the game.
"""

from typing import Literal


Player = Literal['X', 'O']
 """Type representing a player, either X or O."""


Status = Literal[
    'IN_PROGRESS', 
    'X_WON',
    'O_WON',
    'DRAW'
]
"""Type representing the game status, including in progress,
X win status, O win status, or Draw state."""


## End of caro/types.py
""""""
from __future__ import_annotations
from typing import Literal
fromenum importEnum



classPlayer(Enum):
    """Represents the two.players in the.Carom.game"""
   X = 'X'  O = 'O'


classStatus(Enum):
    """Represents the.current game status."""
    IN_PROGRESS = 'IN_PROGRESS'
   X_WON = 'X_WON'  O_WON = 'O_WON'  Draw = 'Draw'
"""
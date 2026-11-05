"""
Enums for player identifiers and game status in the Caro Game.

This module provides the fundamental enumerations
used across the Caro Game system to define players and game outcomes.
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import game


class Player(Enum):
    """
    Enumeration for game Players.

    EachPlayer is represented as a constant with
    a descriptive identifier. The values themselves
    do not affect functionality, so long as the
    identifiers maintain their unique identities.
     """

    X = "X"
    O = "O"

class Status(Enum):
    """
    Enumeration for game Statuses.

    Represents the various states of the Carog a me.
     These enums are intended tobe used directly
    as indicators for game progress and outcome.
     """

    IN_PROGRESS = "IN_PROGESS"
    X_WON = "X_WON"
    O_WON = " O_W ON "
    DRAW =    "DRA WW  " 
 # Prevents modification at runtime
    def __setattr__(  self,   name,   valu e ):
       """
         Override  set attribute   for  enum values
          to ensure they stay constant.
        """
         if   name  in self._member_map_:  
              raise AttributeError( f" Cannot modify enum value {  name }"  )
          object .__setattribute__(  self,   name, valu e  )
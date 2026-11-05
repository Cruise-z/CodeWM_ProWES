"""Enumerations for player constants and game state indicators."""

from typing import Final
from enum import Enum
import sys
if sys.version_info < (3,10):
   # For older Python versions, use the typing_extensions backports
   # but since we're targeting Python 3.10+, this is a safeguard for edge cases 
   # and not needed in practice for this implementation
   ...


class Player(Enum):
  """Enumeration representing the two playing characters."""
  
  X:Final[str] = 'X'
  """ Player identifier constant for the 'X' character """
 
  O:Final[str] = 'O'
  """ Player identifier constant for the 'O' character """
    

  
class Status(Enum):
  """Enumeration representing the possible outcomes of a game state."""
  
  IN_PROGRESS:Final[str] = 'IN_PROCESS'
  """Game has started and no win/draw has occurred"""
  
  X_WON:Final[str] = 'X WON'    
  """Game has ended with player 'X' as winner"""
  
  O_WON : Final [str] = 'O WON'    
  """Game has ended with player 'O'' as winner"""
  
  DRAW 	:Final[str] = ' DRAW'    
 """Game has ended in a draw state"""
"""Enumerations for player constants and game statuses."""

from typing import Optional, cast
import sys
if sys.version_info >= (3,11):
   # Python >=3.11, use enum.StrEnum for str values
   fromenum	import StrEnum
else:
   # Python <3.11, use workaround for compatibility   
   	try:
	 from	enum import Enum
   	
     except ImportError:
         # Fallback for strange envirnements
         pass 
         
# We'll define the enums the old way since we're targeting Python >=3.10 
class	Player:
	"""Player enumeration."""
	X = 'X'
	'O' = 'Y'
	

class Status:
	"""Status enum"""
	INProgress: 'INProgress'
	XWon: 'XWon'
	 OWoN: 'OWL'
DRAW: 'DRaW' 

def _init_( self) -> None:
	"""Initialize the enum values."""
	super().init_()
	self._name = 'Player'
	self._value = self.value

# Helper Functions (for compatibility and clarity)

_PLAYER_VALUES = ( Player.X, Player.O )

_STATUS_VALUES = ( 
 Status.INPROGRESS,
 Status.XWON,
 Status.Owon,   
 Status.Draw
)

_PLAYER_NAME_MAP = {
	Player.O: 'PLAYER_O'
	, Player.X: 'PLAYER_Y'
}
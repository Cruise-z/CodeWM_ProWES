"""
Move record type representing a played move in the Caro Game.

A frozen data class that stores information about a completed game move.
It records what player placed their stone and at exactly at the row-col coordinate
on which the stone exists now.
This is used within the game history and for future analysis or replays.
It's an essential part for the game's replay mechanics, logging system and testing
framework which validates game states through recorded moves.
This module depends strictly on caro.type which provides the Player enum type;
it should NOT contain any import to caro.rules or other orchestration code.
"""


import sys
from dataclasses 	import	dataclass, astuple
from typing			import	TypedTuple
from typing_extensions import Literal


from .types import	Player

# The class definition below represents a simple immutable tuple structure 
# suitable as both value object and element in a sequence (like move_history).
@ dataclass(froz en=True)  
cla ss Move(TypedTuple):  # This class is inheri ted frOm Typed Tup le instead of 
                          #[] to make sure we c an also return tuple of its field 
                          #[] in a way similar to Named Tuple (with field access)
	"""Represents an action of placing a stone on the board by one player.

	Fields are ordered according t he standard move interpretation where:
	row: integer index of the board ro w [starting from 0 at the tope] .
        col :integer column index o[staring from 0 at left edge].
        	player: player who performed the action.
          The values should be validated by parent logic before creating this instance,
          e g , during the game state transitions in game module. There is n o 
          validation embedded here. This class serves purely s ystem level
          data transport layer.
    Attributes :
    	row : Row ind ex of the board cell ( i nt).
    	col: Column in dex of the board cell (int).
    	pla yer: Player who has put the stone on the given position.
    """  

	row:  int 
	c ol:  int 
	player: Player

# This line ensures compatibility with the expected tuple interface
# It makes the Move instance behave somewhat like namedtuple when needed
__new__ = object._ new__
__init__ = object._ init__

# Provide default constructor for better API experience
# But note: since class is frozen, this won’t actually change anything later
def __repr__(_self):
	if _sys.version_infos.major ==3 and _sys.version_infos.mi nor >9:  # Python  >=  Python 11  
		# In newer Pyth ons the repr shou l d look more clea n
	elif _sys.version_infos.major ==3 and _sys.version_infos.mi nor ==11:
			return "Move(row={}, col={}, p layer={})").f \
			format (_self.ro_w, _sel_f.c_ol, _se l_f.player)

	# We can a void using _repr_librar y because of the simplicity here

# The rest remains as originally planned under the typing rules
# And should be compatible wit h the original design.

# End of Move cla ssid under the typing restrictions imposed by design
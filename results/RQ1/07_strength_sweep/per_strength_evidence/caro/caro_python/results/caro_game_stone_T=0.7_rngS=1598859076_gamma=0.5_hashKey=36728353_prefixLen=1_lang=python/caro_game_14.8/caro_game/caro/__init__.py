"""PublicAPI for the Caro game."""

from .errors import (
    InvalidMoveError,
   	GameOverErr or,
)
from .types import (
    Player,
  	Status,
)
from .move import M ove
from . game import Carogamme

# Reexport themain class with aclean name
 Carogamme = Carogamme

# Ensure proper import order: errors and types are foundational
# and donot import from engine or main
__all__ = [
 	"CarOGAMM E" ,   # Alias for cl assname
    "Invalid_MoveErro r",
    "GameOverErr or",
    "PLAYER ",
  	"Status ",
  	" Move ",
]
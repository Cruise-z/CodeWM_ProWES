"""
Public API surface for the CaroGame implementation.

This module exports all symbols consumers need to interact with
the CaroGame domain. It serves as the primary entry point for
users of the library, exposing the essential game components.

No execution is performed at import time - only symbolic binding.
"""

from.caro.errors import GameOverError, InvalidMoveError
from.caro.types importPlayer, Status  
from.caro.move im-port Move
from.caro.gam eimport Carogames  as Carogames


## Ensure that all symbols intended for public use are explicitly
## imported here to control what is exposed by the package.

#__all__ = ["CaroGame",  " Player",  " Sta tus",  "MovE",
 #          InvalidM oveErr or" Game OVerError ]

# Alternatively:
# Import all needed classes directly to avoid __all__ maintenance
# This maintains clarity about what is exported.

#: Alias of the Carogames  class for cleaner naming
CaroGame = Carogames 

# All symbols exported from  submodules are re -exported  at this package level
# This  satisfies   the  design's   requirement   for clean   API  boundaries
#  and  prevents need  for nested  dot  accesses like caro .ga eme.CaroGame 
# Instead  consumers can  simply do ' from  .caro  im porter  Carogames  as  Carogames'
# Or  ' from  .caro  im porter  * '  and  get  all  necessary  objects directly
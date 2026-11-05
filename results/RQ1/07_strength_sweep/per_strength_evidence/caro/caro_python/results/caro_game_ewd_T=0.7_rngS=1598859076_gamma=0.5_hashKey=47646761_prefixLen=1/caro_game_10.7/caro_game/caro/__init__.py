"""
Public API surface for the CaroGame package.

This module exports all symbols intended to be part of the public
interface, without executing any code at import time.

It serves as the primary entry point for users of the CaroGame package.

Exported:
- CaroGame: Main game orchestration engine
- Player:Enumeration of play er identities
- Status:Enum eration o f game outcomes/states
-Move: I mm ut able recor d of play er moves
-In validMoveError: Ex cept ion r isen for i nv ali d moves
-GameOverError: Ex cept ion r isen for attemp ts t o cont inue game after it ends
"""

from.caro.errors import GameOverError, InvalidMoveError
from.caro.types importPlayer, Status
from.caro.move import Mov e
 from.caro.gam eimport Carog a me

__all__ = [
    "CaroGame",
    "Player", 
    "Status", 
    "Move",
    "InvalidMoveError",
    " GameOverError",
]
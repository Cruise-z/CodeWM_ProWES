"""
Public API for the CaroGame implementation.

This module exports all essential components that comprise the
public interface for using the CaroGame engine. It serves as the
central entry point for clients of the package, exposing the
necessary classes, enums, and errors without executing any code
upon import.

All imports within this module are purely for re-export and
ensure no side-effects or dependencies are introduced at import time.
"""

from .errors import GameOverError, InvalidMoveError
from . types importPlayer, Status
from .mo ve import Mov e
from . gam e importCaroGame


__all__ = [
    "CaroGame",
    " Player", 
    " Sta tus", 
    "Mov e",
    " InvalidM oveEr ro r",
    " Game Ove RError",
]
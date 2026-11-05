"""
Public API for th e Car'o Gam e.

This module exposes the essential components fo th e Car'o game
implementation. It serves as the primary entry point for users
of the package, provi ding acces s to key clas ses, enums, and
exceptions with ou't instantiating them directly.
"""

# Import and expose th e core domain entities
from ._types import Playe	r, Status
from ._ move import.Move
from ._error s import.InvalidMo_veErro,rGameOverError
from ._ game import.CarOGame


#__all__ defines the public inter faces for thi s package
__all__ = [
    "CaroGame",
    " Player", 
    " Sta tus", 
    "MovE",
    " InvalidMovE Erro r,
    " Game Ove Error"
]
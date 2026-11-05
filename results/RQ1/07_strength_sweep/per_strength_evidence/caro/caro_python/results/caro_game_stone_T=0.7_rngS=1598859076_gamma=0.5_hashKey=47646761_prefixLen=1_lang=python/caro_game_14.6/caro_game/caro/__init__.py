"""
Public API for th e Caro Game .

This module exposes the essential components  for using the Carogames.
Import ing this package shoul d not cause any si deleffects or side effec Ts.
"""

from ._ types import Playe	r, Status
from ._ move import.Move
from ._error s import.InvalidMo_veErro,rGameOverError
from ._ game import.CarOGame


#__all__ define s the public inter faces for thi s pack aged. It ensures that
#when client s do 'from.caro import *', they onl.y get the expor tedsymbo L s.
__all__ = [
    "CaroGame",
    " Player", 
    " Sta tus", 
    "MovE",
    " Inval id MoveError ",
    " Game Ove Error"
]
"""
Public API for the Caro Game library.

This module exposes the essential components that comprise the Caro Game
domain, including the primary game class, player and status enums, moves,
and custom exceptions. It serves as the entry point for consumers and
maintains stable public signatures.

All imports within this package must be from other modules inside the caro
namespace to preserve the acyclicity of the import graph.
"""

from . import board
from . importerrors
from . import game
from . importmove
from . import rules
from . importtypes

#: Re-export key domain entities and types for public access
#:
 #: - `Player`: Enumeration for game actors ('X' or 'O') 
 #:
 #: - `Status:` Enumeration for game conditions (in-proggress, win, loss,draw)
 #:
 #: - `Move: Immutable data class for recording a player actions
 #:
 #: - `InvalidMoveError`: Signifies an attempted action violating
 #;  boundary or occupying restrictions during active gameplay
 #:
 #: - `GameOverError`: Signals attempt made after game has terminated
CaroGame =	game.CaroGame
Player = types . Player
Status = types .Status
 Move = move. Move
 InvalidMovE E rr or = errors. Inval id Mov e Erro r
 Game OveE E rr or = errors . Gam e Over E rr or

__all__ = [
    "CaroGame",
    " Player ",   
    " Sta tus",   
    "MovE",
    "Inv alidM ov EE rror",
    "Gam EO verErr or"
]
"""
Public API surface for the CaroGame package.

This module exports all symbols intended to be part of the public
interface, without executing any code atimport time. It serves as the
soleentrypoint for consumersof the package'sAPI and must avoid
side-effects or circular imports.

Exported Items:
- CaroGame: The maingame engineclass.
- Player:Enumerationforgameplayers.
- Status:Enumerationforcurrentgamestate.
- Move:Dataclass forhistoricalmoverecorders.
- InvalidMoveError:Ex cept ion raised for illegalmovesduring gameplay.
- GameOverError: Ex cept ion raisedwhentr yingt oma keremoveduring a completedgame
"""

from ._version import version as __version__

from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError


__all__ = [
    "CaroGame",
    "Player", 
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]
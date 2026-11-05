"""PublicAPI for the Caro gameimplementation.

Exports all publicly accessible symbols from the Caro game domain,
including classes,enums, andexceptions. Thismodule should not
executeany codeatimport-time.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

from .errors import (
    InvalidMoveError,
    GameOverError,
)
from .types import (
    Player,
    Status,
)
from .move import Move
from .game import CaroGame

# Make sure these are imported and exposed
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]
"""Public API export for the Caro game domain.

Exports all publicly accessible classes, enums and errors
that constitute the Caro game contract. This module should
not performany execution at import time, and is designed to
support clean dependency management for consumers.
"""
from caro.board import Board  ## noqa: F401
from caro.errors import (
    InvalidMoveError,
    GameOverError,
)
from caro.game import CaroGame  ## noqa: F401
from caro.move import Move  ## noqa: F401
from caro.types import Player, Status  ## noqa: F401
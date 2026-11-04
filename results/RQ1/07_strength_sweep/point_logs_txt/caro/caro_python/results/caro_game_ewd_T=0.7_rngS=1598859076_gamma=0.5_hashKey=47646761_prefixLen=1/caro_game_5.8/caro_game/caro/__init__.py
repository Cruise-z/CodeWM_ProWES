"""
Public API surface for the Caro game implementation.

This module exports all necessary classes, enums, and exceptions that
constitute the public interface of the Caro game package. It serves as the
sole entry point for clients of the package and must not perform any
side-effects or import from environment-specific modules such as the
main executable or testing infrastructure.
"""

from .errors import InvalidMoveError, GameOverError
from .types import Player, Status
from .move import Move
from .game import CaroGame

__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]
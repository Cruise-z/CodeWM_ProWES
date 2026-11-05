"""
Package initialization for the brick breaker game.

This file serves as the package marker and imports the necessary
components to make them available at the package level.
"""

from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score"
]
"""
Package initializer for the Brick Breaker game.

This file serves as the package marker and provides a clean import
surface for the brick_breaker package.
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
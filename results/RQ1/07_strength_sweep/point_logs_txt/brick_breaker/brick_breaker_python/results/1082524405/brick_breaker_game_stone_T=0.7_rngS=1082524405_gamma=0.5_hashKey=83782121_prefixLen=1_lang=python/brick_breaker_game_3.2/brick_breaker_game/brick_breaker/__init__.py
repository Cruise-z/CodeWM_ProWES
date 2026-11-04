"""
Package initialization for the Brick Breaker game.

This file serves as the package marker and provides the public API
for the brick_breaker package.
"""

from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Package version
__version__ = "1.0.0"

# Public API
__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score"
]
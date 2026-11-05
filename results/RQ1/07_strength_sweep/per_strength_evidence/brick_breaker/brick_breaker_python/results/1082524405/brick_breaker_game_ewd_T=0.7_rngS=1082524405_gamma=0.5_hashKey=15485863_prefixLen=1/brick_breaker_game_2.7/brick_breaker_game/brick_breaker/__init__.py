"""
Package initialization for the brick breaker game.

This file serves as the package marker and provides imports
for the main game components to facilitate easier access
from other modules in the package.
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
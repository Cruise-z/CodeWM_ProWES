"""
Package initializer for the brick breaker game.

This file serves as the package marker and provides a clean import surface
for the brick breaker game components.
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
"""
Package initializer for the Brick Breaker game.

This module serves as the package marker and provides
public imports for the game components.
"""

from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import detect_collision
from .score import Score

__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "detect_collision",
    "Score"
]
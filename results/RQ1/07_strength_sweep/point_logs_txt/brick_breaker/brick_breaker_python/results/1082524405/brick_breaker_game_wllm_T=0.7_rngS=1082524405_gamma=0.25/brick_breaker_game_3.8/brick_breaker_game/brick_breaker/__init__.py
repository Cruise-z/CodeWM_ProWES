"""
Package initialization for the Brick Breaker game.

This module serves as the package marker and provides the public interface
for the brick_breaker package. It imports and exposes the core game components
to allow for clean module access and usage.
"""

from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Define what gets imported when someone uses "from brick_breaker import *"
__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score"
]
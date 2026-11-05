"""
Package initializer for the Brick Breaker game.

This file serves as the package marker and provides
the public interface for the brick_breaker module.
"""

# Import all necessary components to make them available
# when someone does "from brick_breaker import *"
from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Define what gets imported with "from brick_breaker import *"
__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score"
]
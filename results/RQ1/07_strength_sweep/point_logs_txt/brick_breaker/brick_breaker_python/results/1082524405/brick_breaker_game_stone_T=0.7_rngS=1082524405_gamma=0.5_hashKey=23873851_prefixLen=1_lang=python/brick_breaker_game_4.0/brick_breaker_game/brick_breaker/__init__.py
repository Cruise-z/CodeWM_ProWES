"""Package initializer for the Brick Breaker game.

This module serves as the package marker and provides a clean import interface
for the game components.
"""

# Expose the main game classes and functions at package level
# This allows users to import directly from the package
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
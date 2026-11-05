"""Package initializer for the Brick Breaker game.

This module serves as the package marker and provides a clean import interface
for the game components.
"""

# Import all necessary modules to make them available at package level
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score
from .game import Game

# Define what gets imported when someone uses "from brick_breaker import *"
__all__ = [
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score",
    "Game"
]
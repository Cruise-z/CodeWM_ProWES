"""Package initializer for the Brick Breaker game.

This module serves as the package marker and provides a clean import surface
for the game components. It ensures all necessary modules are available
when the package is imported.
"""

# Explicitly expose the main game components for easy importing
# This allows users to do things like:
# from brick_breaker import Game, Ball, Paddle, Brick, collision, score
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
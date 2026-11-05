"""
Package initializer for the brick breaker game.

This file serves as the package marker and provides a clean import surface
for the brick breaker game components.
"""

# Import all necessary classes and functions to make them available
# when someone imports from the brick_breaker package
from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Define what gets imported with "from brick_breaker import *"
__all__ = [
    'Game',
    'Ball',
    'Paddle',
    'Brick',
    'check_collision',
    'Score'
]
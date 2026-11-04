"""
Package initialization for the Brick Breaker game.

This module serves as the package marker and provides the public API
for importing game components.
"""

# Import all necessary classes and functions to make them available
# when someone imports from brick_breaker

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
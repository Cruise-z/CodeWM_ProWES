"""Package initialization for the brick breaker game.

This file serves as the package marker and provides a clean import surface
for the brick breaker game components.
"""

# Explicitly define what should be imported when someone does "from brick_breaker import *"
__all__ = [
    'Game',
    'Ball',
    'Paddle',
    'Brick',
    'check_collision',
    'Score'
]

# Import all necessary components to make them available at package level
from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Package version
__version__ = "1.0.0"
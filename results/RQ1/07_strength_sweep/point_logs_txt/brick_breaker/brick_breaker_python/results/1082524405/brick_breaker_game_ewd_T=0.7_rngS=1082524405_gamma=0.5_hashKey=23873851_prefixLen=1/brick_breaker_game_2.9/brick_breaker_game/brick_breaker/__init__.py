"""Package initializer for the Brick Breaker game.

This module serves as the package marker and provides a clean import interface
for the game components. It ensures all necessary modules are available
when the package is imported.
"""

# Explicitly define what gets imported with "from brick_breaker import *"
__all__ = [
    'Game',
    'Ball',
    'Paddle',
    'Brick',
    'Score',
    'check_collision'
]

# Import core game components to make them available at package level
from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import check_collision

# Package version
__version__ = "1.0.0"
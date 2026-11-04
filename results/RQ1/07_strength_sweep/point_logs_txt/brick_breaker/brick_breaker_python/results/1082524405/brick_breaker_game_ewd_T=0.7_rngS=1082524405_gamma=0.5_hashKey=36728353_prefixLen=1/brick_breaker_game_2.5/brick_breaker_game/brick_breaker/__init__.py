"""Package initialization for the brick breaker game."""

# This file is intentionally left empty to mark the directory as a Python package.
# All game components are imported here to provide a clean interface for the package.
# The actual implementation resides in individual modules within this package.

# Import all necessary modules to make them available at package level
# This allows users to import from brick_breaker directly without needing
# to know the internal module structure

from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import detect_collision
from .score import Score

# Define what gets imported when someone does "from brick_breaker import *"
__all__ = [
    'Game',
    'Ball', 
    'Paddle',
    'Brick',
    'detect_collision',
    'Score'
]
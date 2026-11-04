"""Package initializer for the Brick Breaker game.

This package contains all the core modules for the Brick Breaker game,
including game entities, rules, and orchestration logic.
"""

# Import all necessary components to make them available at package level
from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Define what gets imported when someone does "from brick_breaker import *"
__all__ = [
    'Game',
    'Ball',
    'Paddle',
    'Brick',
    'check_collision',
    'Score'
]
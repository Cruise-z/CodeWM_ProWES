"""Package initializer for the Brick Breaker game.

This package contains all the core components needed to run the Brick Breaker game,
including game entities, rules, and orchestration logic.
"""

# Import all necessary modules to make them available at package level
from brick_breaker.game import Game
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score

# Define what gets imported when someone does "from brick_breaker import *"
__all__ = [
    'Game',
    'Ball',
    'Paddle',
    'Brick',
    'check_collision',
    'Score'
]
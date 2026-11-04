"""Package initializer for the Brick Breaker game.

This module serves as the package marker and provides imports
for the core game components to make them easily accessible
from the package level.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score
from .game import Game

__all__ = [
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score",
    "Game"
]
"""Package initializer for the Brick Breaker game.

This module serves as the package marker and provides the public API
for the brick breaker game components.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .game import Game
from .collision import check_collision
from .score import Score

__all__ = [
    "Ball",
    "Paddle",
    "Brick",
    "Game",
    "check_collision",
    "Score"
]
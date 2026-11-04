"""Package initialization for the brick breaker game."""

# Package marker file
# This file can be empty or contain package-level imports
# For this implementation, we'll expose the main classes at package level
# to simplify imports for users of the package

from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score"
]
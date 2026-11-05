"""Package initialization for the brick breaker game."""

# This file is intentionally left empty to mark the directory as a Python package.
# All game components are imported here to provide a clean public API.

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
    "Score",
]
"""Package initialization for the brick breaker game."""

# This file is intentionally left empty to mark the directory as a Python package.
# All game components are imported here to provide a clean public interface
# for the brick_breaker package.

# Import all necessary modules to make them available at package level
from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Define what gets imported with "from brick_breaker import *"
__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score"
]
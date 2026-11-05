"""Package initialization for the brick breaker game."""

# This file is intentionally left empty to mark the directory as a Python package.
# All game components are imported here to provide a clean interface for the package.
# The actual implementations are in separate modules within this package.

__version__ = "1.0.0"
__author__ = "Engineer Alex"

# Import all modules to make them available at package level
# This allows users to import from brick_breaker directly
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
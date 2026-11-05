"""Package initialization for the brick breaker game."""

__version__ = "0.1.0"
__author__ = "Alex"
__email__ = "alex@example.com"

# Import core modules to make them available at package level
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
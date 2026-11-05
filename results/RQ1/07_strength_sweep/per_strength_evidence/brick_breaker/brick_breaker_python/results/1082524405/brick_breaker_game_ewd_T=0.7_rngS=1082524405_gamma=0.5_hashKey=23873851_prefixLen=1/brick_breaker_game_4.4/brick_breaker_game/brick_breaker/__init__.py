"""Package initializer for the Brick Breaker game."""

__version__ = "1.0.0"
__author__ = "AI Engineer"

# Explicitly expose the main game components for easy importing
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
    "Score",
]
"""Package initialization for the brick breaker game."""

# Package marker file
# This file can be empty or contain package-level imports/definitions
# For this project, it serves as a marker for Python to treat the directory as a package

__version__ = "1.0.0"
"""str: The version of the brick breaker package."""

__all__ = [
    "Game",
    "Ball",
    "Paddle",
    "Brick",
    "check_collision",
    "Score"
]
"""List[str]: Public interface of the brick breaker package."""

# Import core components to make them available at package level
from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score

# Explicitly define what gets imported with "from brick_breaker import *"
# This ensures clean and predictable imports for users of the package
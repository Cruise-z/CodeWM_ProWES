"""Package initialization for the brick breaker game."""

# This file is intentionally left empty to mark the directory as a Python package.
# All game components are imported here to provide a clean interface for the package.
# The actual implementations are in separate modules within this package.

# Import all necessary components to make them available at the package level
# This allows users to import from brick_breaker directly, e.g., 
# from brick_breaker import Game, Ball, Paddle, Brick, Score, check_collision

from .game import Game
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import check_collision

# Define what gets imported when someone uses "from brick_breaker import *"
__all__ = ['Game', 'Ball', 'Paddle', 'Brick', 'Score', 'check_collision']
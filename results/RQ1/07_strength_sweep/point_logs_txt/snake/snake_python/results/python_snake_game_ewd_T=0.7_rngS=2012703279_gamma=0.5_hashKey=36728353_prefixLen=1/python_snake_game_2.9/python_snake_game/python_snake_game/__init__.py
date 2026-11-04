"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and exposes
the necessary components for game execution and testing.
"""

# Import and expose the core game components
# This allows users to import from the package directly
# e.g., from python_snake_game import Game, Snake, Food, Collision

from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported with "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]

# Package version (can be used for compatibility checks)
__version__ = "1.0.0"
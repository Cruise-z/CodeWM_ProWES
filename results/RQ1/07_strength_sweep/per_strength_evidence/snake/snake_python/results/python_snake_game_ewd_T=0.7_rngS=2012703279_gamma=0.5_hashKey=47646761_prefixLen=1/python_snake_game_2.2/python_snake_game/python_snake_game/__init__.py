"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes
the core components available for import.
"""

# Import and expose the core game components
# This allows users to directly import from the package
# Example: from python_snake_game import Game, Snake, Food, Collision

from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Package version
__version__ = "1.0.0"

# List of public objects that will be imported with "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]
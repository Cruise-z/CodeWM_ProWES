"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes
the core components available for import.
"""

# Package version
__version__ = "1.0.0"

# Import and expose the main game components
# This allows users to directly import from the package
# Example: from python_snake_game import Game, Snake, Food, Collision

from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported with "from python_snake_game import *"
__all__ = [
    "Game",
    "Snake",
    "Food",
    "Collision"
]
"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes
the core components available for import.
"""

# Import and expose the core game components
# This allows users to import directly from the package
# Example usage:
#   from python_snake_game import Game, Snake, Food, Collision

from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Package version
__version__ = "1.0.0"

# List of public modules
__all__ = [
    "Game",
    "Snake",
    "Food",
    "Collision"
]
"""
Package initialization for the Python Snake Game.

This file initializes the python_snake_game package and makes essential
modules available for import. It ensures that the package structure is
properly set up for the game components.
"""

# Import and expose the main game components
# This allows users to directly import from the package
# Example usage: from python_snake_game import Game, Snake, Food, Collision

from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Package version information
__version__ = "1.0.0"
__author__ = "AI Engineer"

# List of public modules available when importing the package
__all__ = [
    "Game",
    "Snake",
    "Food",
    "Collision"
]
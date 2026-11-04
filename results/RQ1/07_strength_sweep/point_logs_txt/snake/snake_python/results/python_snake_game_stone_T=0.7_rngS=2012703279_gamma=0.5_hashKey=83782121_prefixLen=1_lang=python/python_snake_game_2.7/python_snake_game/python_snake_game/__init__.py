"""
Package initialization for the Python Snake Game.

This file initializes the python_snake_game package and makes essential
modules available for import.
"""

# Import core modules to make them available at package level
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Package version
__version__ = "1.0.0"

# List of public API members
__all__ = [
    "Game",
    "Snake",
    "Food",
    "Collision"
]
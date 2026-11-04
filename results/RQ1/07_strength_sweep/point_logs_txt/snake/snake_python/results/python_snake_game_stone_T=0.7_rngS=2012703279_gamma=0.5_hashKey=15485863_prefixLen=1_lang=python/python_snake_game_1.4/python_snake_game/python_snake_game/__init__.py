"""
Package initialization for the Python Snake Game.

This file initializes the python_snake_game package and makes the core
modules available for import. It ensures that all necessary components
are properly exposed to users of the package.
"""

# Import and expose the core game components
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
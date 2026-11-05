"""
Package initialization for the Python Snake Game.

This file initializes the python_snake_game package and makes
the core modules available for import.
"""

# Explicitly define what should be imported when someone uses "from python_snake_game import *"
__all__ = [
    "Game",
    "Snake",
    "Food",
    "Collision"
]

# Import the core classes to make them available at package level
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Package version (optional but recommended)
__version__ = "1.0.0"
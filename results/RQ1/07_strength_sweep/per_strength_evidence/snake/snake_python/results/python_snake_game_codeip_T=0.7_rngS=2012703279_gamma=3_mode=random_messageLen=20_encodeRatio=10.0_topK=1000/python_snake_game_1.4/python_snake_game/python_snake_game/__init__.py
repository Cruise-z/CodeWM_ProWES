"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes essential
classes available at the package level for easy importing.
"""

# Import and expose the core classes to make them accessible via the package
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone does "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]
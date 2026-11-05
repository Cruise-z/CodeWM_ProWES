"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes key components
available for import. It ensures that all necessary modules are properly
exposed to users of the package.
"""

# Import and expose the main game components
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone uses "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]
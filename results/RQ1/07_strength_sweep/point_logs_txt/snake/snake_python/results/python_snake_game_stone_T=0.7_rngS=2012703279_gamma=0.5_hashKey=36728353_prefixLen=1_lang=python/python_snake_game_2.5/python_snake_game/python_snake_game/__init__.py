"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes
essential components available for import.
"""

# Import and expose the core game components
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported with "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]
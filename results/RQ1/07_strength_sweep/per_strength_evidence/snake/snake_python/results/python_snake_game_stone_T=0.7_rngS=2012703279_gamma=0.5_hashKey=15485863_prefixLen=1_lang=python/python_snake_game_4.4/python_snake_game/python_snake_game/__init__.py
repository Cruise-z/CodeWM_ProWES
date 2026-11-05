"""
Package initialization for the Snake Game.

This file initializes the python_snake_game package and makes the core components
available for import. It ensures that all necessary modules are properly exposed
and accessible to other parts of the application.
"""

# Import and expose the core game components
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone uses "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]
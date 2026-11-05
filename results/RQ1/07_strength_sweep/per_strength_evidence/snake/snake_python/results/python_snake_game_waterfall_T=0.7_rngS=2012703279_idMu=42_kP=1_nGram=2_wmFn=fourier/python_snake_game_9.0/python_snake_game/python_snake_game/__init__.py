"""
Package initialization for the Snake Game.

This module initializes the python_snake_game package and exposes
the core components for use by other modules.
"""

# Import and expose the main game components
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone does "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]
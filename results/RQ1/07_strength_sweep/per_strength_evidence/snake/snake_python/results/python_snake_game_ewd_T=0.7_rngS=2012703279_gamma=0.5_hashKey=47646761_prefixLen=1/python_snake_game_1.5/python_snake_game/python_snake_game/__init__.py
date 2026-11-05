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

# Define what gets imported when someone uses "from python_snake_game import *"
__all__ = ['Game', 'Snake', 'Food', 'Collision']
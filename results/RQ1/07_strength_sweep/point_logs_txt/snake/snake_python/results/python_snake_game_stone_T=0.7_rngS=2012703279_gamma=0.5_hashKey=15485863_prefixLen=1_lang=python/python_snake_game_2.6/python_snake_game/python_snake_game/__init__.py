"""
Package initialization for the Python Snake Game.

This file initializes the python_snake_game package and makes essential
modules available for import.
"""

# Import core game components to make them available at package level
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported with "from python_snake_game import *"
__all__ = ['Game', 'Snake', 'Food', 'Collision']
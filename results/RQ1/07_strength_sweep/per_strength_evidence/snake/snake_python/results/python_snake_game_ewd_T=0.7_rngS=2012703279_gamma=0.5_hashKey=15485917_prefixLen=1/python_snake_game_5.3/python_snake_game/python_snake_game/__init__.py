"""
Package initialization for the python_snake_game.

This file initializes the python_snake_game package and makes
the core modules available for import.
"""

# Import all necessary modules to make them available at package level
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone uses "from python_snake_game import *"
__all__ = ['Game', 'Snake', 'Food', 'Collision']
"""
Package initialization for the python_snake_game.

This file initializes the python_snake_game package and makes
the core components available for import.
"""

# Import the main game components to make them accessible at package level
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported with "from python_snake_game import *"
__all__ = ['Game', 'Snake', 'Food', 'Collision']
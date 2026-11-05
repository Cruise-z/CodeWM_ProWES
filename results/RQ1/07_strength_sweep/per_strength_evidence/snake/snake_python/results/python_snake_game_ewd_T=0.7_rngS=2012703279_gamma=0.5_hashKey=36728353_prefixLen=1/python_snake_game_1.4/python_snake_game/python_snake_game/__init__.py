"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes
essential components available for import.
"""

# Import core game components to make them accessible at package level
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone uses "from python_snake_game import *"
__all__ = ['Game', 'Snake', 'Food', 'Collision']
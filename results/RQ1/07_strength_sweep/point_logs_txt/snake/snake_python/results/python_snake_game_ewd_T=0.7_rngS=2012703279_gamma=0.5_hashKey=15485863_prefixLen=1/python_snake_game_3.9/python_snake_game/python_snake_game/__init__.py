"""
Package initialization for the Python Snake Game.

This file initializes the python_snake_game package and makes
the core components available for import.
"""

# Import all necessary modules to expose them at package level
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone uses "from python_snake_game import *"
__all__ = ['Game', 'Snake', 'Food', 'Collision']
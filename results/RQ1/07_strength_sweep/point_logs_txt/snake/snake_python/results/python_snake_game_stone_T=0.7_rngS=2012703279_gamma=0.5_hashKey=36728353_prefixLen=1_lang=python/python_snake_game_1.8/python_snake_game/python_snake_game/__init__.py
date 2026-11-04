"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes
essential components available for import.
"""

# This file can be empty or contain package-level initialization code
# For now, we'll keep it minimal as the package structure is simple
# and all functionality is exposed through the individual modules

__version__ = "0.1.0"
__author__ = "AI Engineer"

# Explicitly expose the main classes for easier imports
# This allows users to do:
# from python_snake_game import Game, Snake, Food, Collision
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported with "from python_snake_game import *"
__all__ = ["Game", "Snake", "Food", "Collision"]
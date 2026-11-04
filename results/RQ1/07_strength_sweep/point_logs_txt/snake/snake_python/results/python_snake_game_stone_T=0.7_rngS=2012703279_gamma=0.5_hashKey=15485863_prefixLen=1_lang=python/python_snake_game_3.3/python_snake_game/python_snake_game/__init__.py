"""
Package initialization for the Snake Game.

This file initializes the python_snake_game package and makes the core components
available for import. It ensures that all necessary modules are properly exposed
to users of the package.
"""

# Import and expose the core game components
# This allows users to directly import from the package without needing to know
# the internal module structure
from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Define what gets imported when someone uses "from python_snake_game import *"
__all__ = [
    "Game",
    "Snake",
    "Food",
    "Collision"
]
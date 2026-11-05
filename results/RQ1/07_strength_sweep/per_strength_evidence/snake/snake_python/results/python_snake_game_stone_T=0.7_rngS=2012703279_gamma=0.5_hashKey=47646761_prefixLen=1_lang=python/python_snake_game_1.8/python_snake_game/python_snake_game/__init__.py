"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and makes
the core components available for import.
"""

# Import and expose the core game components
# This allows users to import directly from the package
# e.g., from python_snake_game import Game, Snake, Food, Collision

from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

# Package version
__version__ = "1.0.0"

# Package metadata
__author__ = "AI Engineer"
__email__ = "ai.engineer@example.com"

# Define what gets imported with "from python_snake_game import *"
__all__ = [
    "Game",
    "Snake",
    "Food",
    "Collision"
]
"""
Package initialization for the Python Snake Game.

This file initializes the python_snake_game package and makes
the core modules available for import.
"""

# Explicitly define what should be imported when someone uses "from python_snake_game import *"
__all__ = [
    "game",
    "snake",
    "food",
    "collision"
]

# Import and expose the core modules
from . import game
from . import snake
from . import food
from . import collision

# Package version
__version__ = "1.0.0"
"""
Package initialization for the python_snake_game.

This module initializes the python_snake_game package and exposes
the necessary classes for external usage.
"""

from .game import Game
from .snake import Snake
from .food import Food
from .collision import Collision

__all__ = ["Game", "Snake", "Food", "Collision"]
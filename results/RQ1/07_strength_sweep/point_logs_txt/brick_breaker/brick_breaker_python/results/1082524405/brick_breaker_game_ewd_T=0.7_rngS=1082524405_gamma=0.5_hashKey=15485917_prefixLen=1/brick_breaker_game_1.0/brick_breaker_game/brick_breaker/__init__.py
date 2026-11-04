"""
Package initialization for the Brick Breaker game.

This module serves as the package marker and provides
the public interface for the brick_breaker package.
"""

# Import the main game class to make it available at package level
from .game import Game

# Define what gets imported with "from brick_breaker import *"
__all__ = ['Game']
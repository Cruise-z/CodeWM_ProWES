"""
Package initialization for the Brick Breaker game.

This module serves as the package marker and provides the public API
surface for the brick_breaker package.
"""

# Import and expose the main Game class for easy access
from .game import Game

# Define what gets imported when someone uses "from brick_breaker import *"
__all__ = ["Game"]
"""Package initializer for the Brick Breaker game.

This file serves as the package marker and provides a clean import surface
for the brick breaker game components.
"""

# Expose the main game class for easy importing
from .game import Game

# Define what gets imported with "from brick_breaker import *"
__all__ = ['Game']
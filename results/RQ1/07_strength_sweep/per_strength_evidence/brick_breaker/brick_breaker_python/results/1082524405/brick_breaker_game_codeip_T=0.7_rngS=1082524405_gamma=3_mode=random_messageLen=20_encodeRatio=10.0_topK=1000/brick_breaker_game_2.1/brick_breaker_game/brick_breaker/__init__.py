"""Package initializer for the Brick Breaker game.

This package contains all the core components for the Brick Breaker game,
including game entities, rules, and orchestration logic.
"""

# Import and expose the main Game class for easy access
from .game import Game

# Define what should be imported when using "from brick_breaker import *"
__all__ = ['Game']
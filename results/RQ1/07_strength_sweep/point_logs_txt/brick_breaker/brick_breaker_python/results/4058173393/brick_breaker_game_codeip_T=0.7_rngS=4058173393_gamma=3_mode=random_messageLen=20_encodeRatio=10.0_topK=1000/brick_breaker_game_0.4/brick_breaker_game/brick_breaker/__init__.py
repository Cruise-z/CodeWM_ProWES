"""Package initialization for the brick breaker game."""

# This file serves as a package marker and can be used to expose
# public interfaces or perform package-level initialization.

# Import and expose the main Game class for convenient access
from .game import Game

# Define what gets imported when someone does "from brick_breaker import *"
__all__ = ["Game"]
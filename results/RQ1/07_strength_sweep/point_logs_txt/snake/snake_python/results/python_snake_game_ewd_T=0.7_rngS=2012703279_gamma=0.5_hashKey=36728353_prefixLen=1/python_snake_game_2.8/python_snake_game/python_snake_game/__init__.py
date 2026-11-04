"""
Package initialization for the Python Snake Game.

This module initializes the python_snake_game package and exposes
the necessary components for game orchestration.
"""

# Import and expose the Game class for package users
from .game import Game

# Define package version
__version__ = "1.0.0"

# Define package metadata
__author__ = "AI Engineer"
__email__ = "ai.engineer@example.com"

# Package documentation
__doc__ = """
Python Snake Game Package

This package provides the core implementation of the classic Snake game
using Pygame. It follows a modular design with clear separation of
concerns between game orchestration, domain entities, and collision rules.

Modules:
- game: Implements the main game loop and orchestration
- snake: Handles snake movement and growth logic
- food: Manages food generation and positioning
- collision: Provides collision detection functionality

Usage:
    from python_snake_game import Game
    game = Game()
    game.run_game()
"""
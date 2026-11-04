"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions for game logic.
"""

from .bird import Bird
from .pipe import Pipe
from .game import Game
from .collision import bird_hits_boundary, bird_hits_pipe

# Expose the main classes and collision functions at package level
__all__ = ['Bird', 'Pipe', 'Game', 'bird_hits_boundary', 'bird_hits_pipe']
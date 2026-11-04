"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions needed to interact
with the game logic without requiring internal module details.
"""

from .bird import Bird
from .pipe import Pipe
from .game import Game
from .collision import bird_hits_boundary, bird_hits_pipe, rects_intersect

# Expose the main classes and functions at the package level
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'bird_hits_boundary',
    'bird_hits_pipe',
    'rects_intersect'
]
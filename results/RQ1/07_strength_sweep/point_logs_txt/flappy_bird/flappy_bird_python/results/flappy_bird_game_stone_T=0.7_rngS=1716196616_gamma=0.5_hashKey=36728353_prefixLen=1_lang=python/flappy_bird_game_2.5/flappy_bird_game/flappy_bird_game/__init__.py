"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions needed to
interact with the game logic.
"""

from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)
from .game import Game

# Export all public classes and functions for easy importing
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'bird_hits_boundary',
    'bird_hits_pipe',
    'rects_intersect'
]
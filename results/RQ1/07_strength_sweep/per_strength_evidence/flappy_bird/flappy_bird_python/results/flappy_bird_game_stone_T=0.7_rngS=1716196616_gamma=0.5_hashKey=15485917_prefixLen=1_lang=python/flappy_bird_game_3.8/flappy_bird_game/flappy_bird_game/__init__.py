"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and helper functions
for use in both runtime and testing contexts.
"""

from .bird import Bird
from .pipe import Pipe
from .game import Game
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)

# Explicitly define what gets imported with "from flappy_bird_game import *"
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'bird_hits_boundary',
    'bird_hits_pipe',
    'rects_intersect'
]
"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions for game mechanics.
"""

from .bird import Bird
from .pipe import Pipe
from .game import Game
from .collision import (
    rects_intersect,
    bird_hits_boundary,
    bird_hits_pipe
)

# Explicitly define what gets imported with "from flappy_bird_game import *"
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'rects_intersect',
    'bird_hits_boundary',
    'bird_hits_pipe'
]
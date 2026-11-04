"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions for game development.
"""

from .bird import Bird
from .pipe import Pipe
from .collision import (
    rects_intersect,
    bird_hits_boundary,
    bird_hits_pipe
)
from .game import Game

# Define what gets imported when someone does "from flappy_bird_game import *"
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'rects_intersect',
    'bird_hits_boundary',
    'bird_hits_pipe'
]
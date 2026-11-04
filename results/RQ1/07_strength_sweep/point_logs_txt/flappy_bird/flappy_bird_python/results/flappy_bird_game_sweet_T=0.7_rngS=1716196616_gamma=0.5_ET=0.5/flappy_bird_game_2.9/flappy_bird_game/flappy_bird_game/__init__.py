"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions needed to interact with
the game logic in a deterministic, step-based manner.
"""

from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)
from .game import Game

# Define what gets imported with "from flappy_bird_game import *"
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'bird_hits_boundary',
    'bird_hits_pipe',
    'rects_intersect'
]
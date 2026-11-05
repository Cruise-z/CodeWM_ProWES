"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions needed to interact
with the game logic in a deterministic, headless manner.
"""

from .bird import Bird
from .pipe import Pipe
from .game import Game
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)

# Define what gets imported when someone does "from flappy_bird_game import *"
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'bird_hits_boundary',
    'bird_hits_pipe',
    'rects_intersect'
]
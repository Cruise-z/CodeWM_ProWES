"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions needed to interact
with the game mechanics without requiring internal module details.
"""

from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.game import Game
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)

# Explicitly define what should be imported with "from flappy_bird_game import *"
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'bird_hits_boundary',
    'bird_hits_pipe',
    'rects_intersect'
]
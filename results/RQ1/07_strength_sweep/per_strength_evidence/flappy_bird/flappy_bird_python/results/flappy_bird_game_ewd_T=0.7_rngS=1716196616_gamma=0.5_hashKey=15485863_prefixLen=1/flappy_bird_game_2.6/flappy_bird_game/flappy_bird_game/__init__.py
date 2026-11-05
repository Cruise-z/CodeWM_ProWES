"""
Public API for the Flappy Bird game implementation.
This module exposes the core classes and functions for game mechanics.
"""

from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.game import Game
from flappy_bird_game.collision import (
    rects_intersect,
    bird_hits_boundary,
    bird_hits_pipe
)

# Expose the main classes and collision helper functions
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'rects_intersect',
    'bird_hits_boundary',
    'bird_hits_pipe'
]
"""
Public API for the Flappy Bird game implementation.

This module exposes the core classes and functions that constitute the
public interface of the flappy_bird_game package. It allows users to
import and utilize the game components without needing to know the internal
structure of the package.
"""

from .bird import Bird
from .pipe import Pipe
from .game import Game
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)

# Define what gets imported with "from flappy_bird_game import *"
__all__ = [
    'Bird',
    'Pipe',
    'Game',
    'bird_hits_boundary',
    'bird_hits_pipe',
    'rects_intersect'
]
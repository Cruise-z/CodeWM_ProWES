"""Public API for the Flappy Bird game implementation."""

from .bird import Bird
from .pipe import Pipe
from .game import Game
from .collision import bird_hits_boundary, bird_hits_pipe, rects_intersect

# Expose the main classes and functions for external use
__all__ = [
    "Bird",
    "Pipe",
    "Game",
    "bird_hits_boundary",
    "bird_hits_pipe",
    "rects_intersect"
]
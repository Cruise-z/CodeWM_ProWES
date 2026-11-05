"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if bird hits the top or bottom boundary of the world."""
    bird_bounds = bird.bounds()
    top, bottom = bird_bounds[1], bird_bounds[3]
    
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if bird collides with the pipe (upper or lower region)."""
    bird_bounds = bird.bounds()
    upper_pipe, lower_pipe = pipe.body_regions(world_height)
    
    return (rects_intersect(bird_bounds, upper_pipe) or 
            rects_intersect(bird_bounds, lower_pipe))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Rectangles are represented as (left, top, right, bottom).
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    return (a_left < b_right and 
            a_right > b_left and 
            a_top < b_bottom and 
            a_bottom > b_top)
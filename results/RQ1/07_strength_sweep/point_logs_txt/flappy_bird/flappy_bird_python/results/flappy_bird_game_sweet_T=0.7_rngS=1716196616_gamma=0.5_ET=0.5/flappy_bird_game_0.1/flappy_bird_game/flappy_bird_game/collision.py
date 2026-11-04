"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world."""
    bird_bounds = bird.bounds()
    top, bottom = bird_bounds[1], bird_bounds[3]
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with the pipe (upper or lower body)."""
    bird_bounds = bird.bounds()
    upper_pipe_rect, lower_pipe_rect = pipe.body_regions(world_height)
    
    # Check collision with either pipe body
    return (rects_intersect(bird_bounds, upper_pipe_rect) or 
            rects_intersect(bird_bounds, lower_pipe_rect))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Each rectangle is defined as (left, top, right, bottom).
    """
    left_a, top_a, right_a, bottom_a = rect_a
    left_b, top_b, right_b, bottom_b = rect_b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # rect_a is to the left of rect_b
        right_b <= left_a or  # rect_b is to the left of rect_a
        bottom_a <= top_b or  # rect_a is above rect_b
        bottom_b <= top_a):   # rect_b is above rect_a
        return False
    
    # If we reach here, rectangles must intersect
    return True
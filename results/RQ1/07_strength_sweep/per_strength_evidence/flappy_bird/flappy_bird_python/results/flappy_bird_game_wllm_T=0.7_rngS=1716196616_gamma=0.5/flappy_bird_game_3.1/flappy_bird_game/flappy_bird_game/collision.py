"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries/pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary.

    Args:
        bird: Bird object to check
        world_height: Height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    bounds = bird.bounds()
    return bounds[1] < 0 or bounds[3] > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: Bird object to check
        pipe: Pipe object to check collision with
        world_height: Height of the game world

    Returns:
        True if collision occurs, False otherwise
    """
    bird_bounds = bird.bounds()
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Check if bird is within the pipe's horizontal range
    if (bird_bounds[0] < pipe.x + pipe.width and 
        bird_bounds[2] > pipe.x):
        
        # Check if bird is above the gap or below the gap
        if (bird_bounds[3] < gap_top or 
            bird_bounds[1] > gap_bottom):
            return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    # Check if rectangles don't overlap
    if (a[2] <= b[0] or  # a is left of b
        a[0] >= b[2] or  # a is right of b
        a[3] <= b[1] or  # a is above b
        a[1] >= b[3]):   # a is below b
        return False
    
    return True
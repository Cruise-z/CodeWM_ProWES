"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the game world.

    Args:
        bird: The bird object to check
        world_height: Total height of the game world

    Returns:
        True if the bird hits either boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has collided with a pipe.

    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: Total height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), lower_rect))


def rects_intersect(a: Tuple[float, float, float, float], b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        a: First rectangle as (x, y, width, height)
        b: Second rectangle as (x, y, width, height)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    # Unpack rectangle data
    ax, ay, aw, ah = a
    bx, by, bw, bh = b
    
    # Check if rectangles do NOT intersect
    if (ax + aw <= bx or  # a is completely to the left of b
        bx + bw <= ax or  # b is completely to the left of a
        ay + ah <= by or  # a is completely above b
        by + bh <= ay):   # b is completely above a
        return False
    
    # If we reach here, rectangles must intersect
    return True
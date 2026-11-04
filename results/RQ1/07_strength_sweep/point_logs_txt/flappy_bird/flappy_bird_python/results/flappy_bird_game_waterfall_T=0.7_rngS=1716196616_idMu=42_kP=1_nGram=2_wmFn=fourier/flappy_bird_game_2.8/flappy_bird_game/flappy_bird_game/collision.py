"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The bird instance to check
        world_height: The total height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if top <= 0 or bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: The bird instance to check
        pipe: The pipe instance to check against
        world_height: The total height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_width, upper_height = upper_rect
    lower_left, lower_top, lower_width, lower_height = lower_rect
    
    # Check if bird intersects with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                       (upper_left, upper_top, upper_width, upper_height)):
        return True
    
    # Check if bird intersects with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                       (lower_left, lower_top, lower_width, lower_height)):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

    Args:
        a: First rectangle as (x, y, width, height)
        b: Second rectangle as (x, y, width, height)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    ax, ay, aw, ah = a
    bx, by, bw, bh = b
    
    # Check if rectangles don't overlap
    if ax + aw <= bx or bx + bw <= ax or ay + ah <= by or by + bh <= ay:
        return False
    
    return True
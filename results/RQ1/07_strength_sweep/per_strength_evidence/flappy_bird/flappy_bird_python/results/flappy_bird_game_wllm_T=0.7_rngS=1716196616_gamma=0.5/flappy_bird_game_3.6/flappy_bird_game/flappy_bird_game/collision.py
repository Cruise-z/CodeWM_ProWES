"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.

    Args:
        bird: The bird object to check
        world_height: Total height of the game world

    Returns:
        True if the bird has hit a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower body).

    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: Total height of the game world

    Returns:
        True if the bird has hit the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipe rectangles)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), lower_rect))


def rects_intersect(a: Tuple[float, float, float, float], b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Rectangles are represented as (x, y, width, height).
    Two rectangles intersect if their projections on both axes overlap.
    
    Args:
        a: First rectangle as (x, y, width, height)
        b: Second rectangle as (x, y, width, height)
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    ax, ay, aw, ah = a
    bx, by, bw, bh = b
    
    # Check if rectangles don't overlap on either axis
    if (ax + aw <= bx or  # a is completely to the left of b
        bx + bw <= ax or  # b is completely to the left of a
        ay + ah <= by or  # a is completely above b
        by + bh <= ay):   # b is completely above a
        return False
    
    # If we reach here, rectangles must intersect
    return True
"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The bird object
        world_height: Total height of the game world

    Returns:
        True if bird hits boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Total height of the game world

    Returns:
        True if bird collides with pipe, False otherwise
    """
    # Get bird bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), lower_rect):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

    Args:
        a: First rectangle as (x, y, width, height)
        b: Second rectangle as (x, y, width, height)

    Returns:
        True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_width, a_height = a
    b_left, b_top, b_width, b_height = b
    
    a_right = a_left + a_width
    a_bottom = a_top + a_height
    b_right = b_left + b_width
    b_bottom = b_top + b_height
    
    # Check if rectangles don't overlap
    if a_right <= b_left or b_right <= a_left or a_bottom <= b_top or b_bottom <= a_top:
        return False
    
    return True
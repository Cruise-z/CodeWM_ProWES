"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundaries of the world.

    Args:
        bird: The bird instance to check
        world_height: The total height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top < 0 or bottom > world_height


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
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_width, upper_height = upper_rect
    lower_left, lower_top, lower_width, lower_height = lower_rect
    
    # Check collision with upper pipe
    if (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                        (upper_left, upper_top, upper_width, upper_height))):
        return True
    
    # Check collision with lower pipe
    if (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                        (lower_left, lower_top, lower_width, lower_height))):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

    Args:
        a: First rectangle as (left, top, width, height)
        b: Second rectangle as (left, top, width, height)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    left_a, top_a, width_a, height_a = a
    left_b, top_b, width_b, height_b = b
    
    right_a = left_a + width_a
    bottom_a = top_a + height_a
    right_b = left_b + width_b
    bottom_b = top_b + height_b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True
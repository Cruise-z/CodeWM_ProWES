"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundaries of the world.

    Args:
        bird: The bird object to check
        world_height: Height of the game world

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
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: Height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    
    # Check if bird intersects with either pipe region
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                        (upper_left, upper_top, upper_right, upper_bottom)) or
        rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                        (lower_left, lower_top, lower_right, lower_bottom))):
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
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't intersect
    if (a_right <= b_left or  # a is left of b
        a_left >= b_right or  # a is right of b
        a_bottom <= b_top or  # a is above b
        a_top >= b_bottom):   # a is below b
        return False
    
    return True
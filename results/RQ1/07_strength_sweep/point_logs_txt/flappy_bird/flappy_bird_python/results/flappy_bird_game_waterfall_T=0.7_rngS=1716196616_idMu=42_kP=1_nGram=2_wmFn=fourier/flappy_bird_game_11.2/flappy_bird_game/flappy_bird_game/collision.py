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
        True if the bird hits either the top or bottom boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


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
    # Get the bounding rectangles for the pipe sections
    upper_pipe_rect, lower_pipe_rect = pipe.body_regions(world_height)
    
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird intersects with either pipe section
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_pipe_rect) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_pipe_rect))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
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
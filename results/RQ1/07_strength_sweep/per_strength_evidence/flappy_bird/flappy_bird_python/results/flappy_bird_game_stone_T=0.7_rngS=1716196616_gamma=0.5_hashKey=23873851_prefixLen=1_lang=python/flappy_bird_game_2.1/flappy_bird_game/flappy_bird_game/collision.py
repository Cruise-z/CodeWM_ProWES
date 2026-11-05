"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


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
    if (a_right <= b_left or 
        b_right <= a_left or 
        a_bottom <= b_top or 
        b_bottom <= a_top):
        return False
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird: The bird object to check
        world_height: Height of the game world
        
    Returns:
        True if the bird hits a boundary, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return bird_top < 0 or bird_bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has collided with a pipe.
    
    Args:
        bird: The bird object to check
        pipe: The pipe object to check
        world_height: Height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe body
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect))
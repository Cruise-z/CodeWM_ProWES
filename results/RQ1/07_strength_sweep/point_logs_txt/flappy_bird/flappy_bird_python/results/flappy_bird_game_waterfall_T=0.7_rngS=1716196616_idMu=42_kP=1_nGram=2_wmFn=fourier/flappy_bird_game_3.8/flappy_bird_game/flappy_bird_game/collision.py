"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    # Check if rectangles don't intersect
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
        
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundaries.
    
    Args:
        bird: The bird instance to check
        world_height: Total height of the game world
        
    Returns:
        True if bird hits boundary, False otherwise
    """
    if not bird.alive:
        return False
        
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird hits any part of the pipe (upper or lower body).
    
    Args:
        bird: The bird instance to check
        pipe: The pipe instance to check against
        world_height: Total height of the game world
        
    Returns:
        True if bird hits pipe, False otherwise
    """
    if not bird.alive or not pipe.active:
        return False
        
    # Get the bounding rectangles for the pipe's upper and lower bodies
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Get the bird's bounding box
    bird_rect = bird.bounds()
    
    # Check if bird intersects with either pipe body
    return (rects_intersect(bird_rect, upper_rect) or 
            rects_intersect(bird_rect, lower_rect))
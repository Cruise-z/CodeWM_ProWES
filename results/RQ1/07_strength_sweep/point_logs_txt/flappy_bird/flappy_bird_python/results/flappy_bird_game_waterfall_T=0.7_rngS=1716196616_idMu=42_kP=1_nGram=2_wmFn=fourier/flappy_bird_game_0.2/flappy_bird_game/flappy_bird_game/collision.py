"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries/pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): First rectangle as (left, top, right, bottom)
        b (Tuple[float, float, float, float]): Second rectangle as (left, top, right, bottom)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird hits boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    left, top, right, bottom = bird_bounds
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird hits any part of the pipe (upper or lower body).
    
    Args:
        bird (Bird): The bird object
        pipe (Pipe): The pipe object
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird hits pipe, False otherwise
    """
    # Get bird bounding box
    bird_bounds = bird.bounds()
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe body
    return (rects_intersect(bird_bounds, upper_rect) or 
            rects_intersect(bird_bounds, lower_rect))
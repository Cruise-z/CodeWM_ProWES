"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and game elements.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a (left, top, right, bottom)
        b (Tuple[float, float, float, float]): Rectangle b (left, top, right, bottom)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    # Check if rectangles don't intersect
    if (right_a <= left_b or  # a is to the left of b
        right_b <= left_a or  # b is to the left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird hits boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower section).
    
    Args:
        bird (Bird): The bird object
        pipe (Pipe): The pipe object
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird hits pipe, False otherwise
    """
    # Get bird's bounding box
    bird_bounds = bird.bounds()
    
    # Get pipe's body regions (upper and lower sections)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe section
    return (rects_intersect(bird_bounds, upper_rect) or 
            rects_intersect(bird_bounds, lower_rect))
"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries,
and between bird and pipe components.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a as (left, top, right, bottom)
        b (Tuple[float, float, float, float]): Rectangle b as (left, top, right, bottom)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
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
        bird (Bird): The bird object to check
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if bird hits boundary, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return bird_top <= 0 or bird_bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower section).
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check against
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if bird hits pipe, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    bird_rect = (bird_left, bird_top, bird_right, bird_bottom)
    
    # Get the upper and lower pipe regions
    upper_pipe_rect, lower_pipe_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect(bird_rect, upper_pipe_rect) or 
            rects_intersect(bird_rect, lower_pipe_rect))
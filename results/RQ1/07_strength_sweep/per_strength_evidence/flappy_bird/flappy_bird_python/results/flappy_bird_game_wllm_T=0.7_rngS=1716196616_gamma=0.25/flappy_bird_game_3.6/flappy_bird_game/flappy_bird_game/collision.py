"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the game world.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with the pipe (either upper or lower region).
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check against.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if _rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect):
        return True
    
    # Check collision with lower pipe
    if _rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect):
        return True
    
    return False


def _rects_intersect(a: Tuple[float, float, float, float], b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a as (left, top, right, bottom).
        b (Tuple[float, float, float, float]): Rectangle b as (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap
    if a_right <= b_left or b_right <= a_left or a_bottom <= b_top or b_bottom <= a_top:
        return False
    
    # If we reach here, rectangles must intersect
    return True
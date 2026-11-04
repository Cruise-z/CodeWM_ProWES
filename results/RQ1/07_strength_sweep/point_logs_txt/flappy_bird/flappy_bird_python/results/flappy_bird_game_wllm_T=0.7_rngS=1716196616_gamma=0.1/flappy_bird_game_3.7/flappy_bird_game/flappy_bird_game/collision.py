"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries/pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird entity to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird has hit a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if top <= 0 or bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower section).
    
    Args:
        bird (Bird): The bird entity to check.
        pipe (Pipe): The pipe entity to check against.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird has hit the pipe, False otherwise.
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's upper and lower body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], b: Tuple[float, float, float, float]) -> bool:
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
    
    return True
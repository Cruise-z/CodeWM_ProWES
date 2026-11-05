"""
Collision detection module for the Flappy Bird game.
This module contains pure functions for detecting collisions between
the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird entity to check
        world_height (int): Height of the game world
        
    Returns:
        bool: True if bird hits boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    top = bird_bounds[1]
    bottom = bird_bounds[3]
    
    # Bird hits top boundary if its top is above 0
    if top < 0:
        return True
    
    # Bird hits bottom boundary if its bottom is below world height
    if bottom > world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.
    
    Args:
        bird (Bird): The bird entity to check
        pipe (Pipe): The pipe entity to check against
        world_height (int): Height of the game world
        
    Returns:
        bool: True if bird collides with pipe, False otherwise
    """
    # Get bird bounds
    bird_bounds = bird.bounds()
    
    # Get pipe body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect(bird_bounds, upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect(bird_bounds, lower_rect):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): First rectangle (left, top, right, bottom)
        rect_b (Tuple[float, float, float, float]): Second rectangle (left, top, right, bottom)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = rect_a
    left_b, top_b, right_b, bottom_b = rect_b
    
    # Check if rectangles don't overlap
    if right_a <= left_b or right_b <= left_a:
        return False
    
    if bottom_a <= top_b or bottom_b <= top_a:
        return False
    
    return True
"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries,
and between bird and pipe bodies.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if bird hits the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird hits boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if bird collides with any part of the pipe (upper or lower body).
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check against
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird collides with pipe, False otherwise
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                       upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                       lower_rect):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): First rectangle (x, y, width, height)
        rect_b (Tuple[float, float, float, float]): Second rectangle (x, y, width, height)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_width, a_height = rect_a
    b_left, b_top, b_width, b_height = rect_b
    
    a_right = a_left + a_width
    a_bottom = a_top + a_height
    b_right = b_left + b_width
    b_bottom = b_top + b_height
    
    # Check if rectangles don't overlap
    if (a_left >= b_right or b_left >= a_right or 
        a_top >= b_bottom or b_top >= a_bottom):
        return False
    
    return True
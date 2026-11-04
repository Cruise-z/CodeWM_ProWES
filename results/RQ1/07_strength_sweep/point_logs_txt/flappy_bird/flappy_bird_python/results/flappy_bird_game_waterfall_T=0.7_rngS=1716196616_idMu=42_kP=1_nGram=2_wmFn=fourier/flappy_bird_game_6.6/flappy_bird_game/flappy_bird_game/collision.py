"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundaries of the world.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    # Check if bird hits top boundary
    if bird.y <= 0:
        return True
    
    # Check if bird hits bottom boundary
    if bird.y + bird.height >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's body regions (upper and lower parts)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    
    # Check if bird intersects with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                       (upper_left, upper_top, upper_right, upper_bottom)):
        return True
    
    # Check if bird intersects with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                       (lower_left, lower_top, lower_right, lower_bottom)):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                    b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle A (left, top, right, bottom).
        b (Tuple[float, float, float, float]): Rectangle B (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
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
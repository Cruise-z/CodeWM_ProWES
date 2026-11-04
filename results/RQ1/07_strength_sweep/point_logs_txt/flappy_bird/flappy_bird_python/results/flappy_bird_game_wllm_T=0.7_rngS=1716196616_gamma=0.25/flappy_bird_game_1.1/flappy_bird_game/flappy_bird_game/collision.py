"""Collision detection functions for the Flappy Bird game."""

from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with the pipe.
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions
    upper_region, lower_region = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_region
    lower_left, lower_top, lower_right, lower_bottom = lower_region
    
    # Check collision with upper pipe
    if (bird_left < upper_right and 
        bird_right > upper_left and 
        bird_top < upper_bottom and 
        bird_bottom > upper_top):
        return True
    
    # Check collision with lower pipe
    if (bird_left < lower_right and 
        bird_right > lower_left and 
        bird_top < lower_bottom and 
        bird_bottom > lower_top):
        return True
    
    return False


def rects_intersect(a: tuple, b: tuple) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a (tuple): First rectangle as (left, top, right, bottom).
        b (tuple): Second rectangle as (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    return (a_left < b_right and 
            a_right > b_left and 
            a_top < b_bottom and 
            a_bottom > b_top)
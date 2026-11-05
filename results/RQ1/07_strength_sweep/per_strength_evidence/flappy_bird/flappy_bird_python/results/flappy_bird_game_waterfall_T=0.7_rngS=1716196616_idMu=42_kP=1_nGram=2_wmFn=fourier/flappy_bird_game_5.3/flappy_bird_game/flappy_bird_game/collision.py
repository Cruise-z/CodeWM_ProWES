"""Collision detection functions for Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundaries of the world.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    # Get bird's bounding box
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check against.
        world_height (int): Height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    
    # Check if bird intersects with upper pipe region
    if (bird_left < upper_right and 
        bird_right > upper_left and 
        bird_top < upper_bottom and 
        bird_bottom > upper_top):
        return True
    
    # Check if bird intersects with lower pipe region
    if (bird_left < lower_right and 
        bird_right > lower_left and 
        bird_top < lower_bottom and 
        bird_bottom > lower_top):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): First rectangle (left, top, right, bottom).
        b (Tuple[float, float, float, float]): Second rectangle (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    return (left_a < right_b and 
            right_a > left_b and 
            top_a < bottom_b and 
            bottom_a > top_b)
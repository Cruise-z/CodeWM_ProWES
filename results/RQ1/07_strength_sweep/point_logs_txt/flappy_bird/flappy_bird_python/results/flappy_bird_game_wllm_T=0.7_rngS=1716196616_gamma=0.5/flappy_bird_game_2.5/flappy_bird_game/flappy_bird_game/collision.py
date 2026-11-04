"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a as (left, top, right, bottom).
        b (Tuple[float, float, float, float]): Rectangle b as (left, top, right, bottom).
        
    Returns:
        bool: True if rectangles intersect, False otherwise.
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    # Check if rectangles don't intersect
    if (right_a <= left_b or 
        right_b <= left_a or 
        bottom_a <= top_b or 
        bottom_b <= top_a):
        return False
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary.
    
    Args:
        bird (Bird): The bird object.
        world_height (int): Total height of the game world.
        
    Returns:
        bool: True if bird hits boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if top <= 0 or bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird hits any part of the pipe.
    
    Args:
        bird (Bird): The bird object.
        pipe (Pipe): The pipe object.
        world_height (int): Total height of the game world.
        
    Returns:
        bool: True if bird hits pipe, False otherwise.
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with upper or lower pipe
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect) or
        rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect)):
        return True
    
    return False
"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Rectangles are defined as (left, top, right, bottom) or (x, y, width, height).
    This function works with both formats as long as they follow the same convention.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    # Check if rectangles don't overlap
    if right_a <= left_b or right_b <= left_a:
        return False
    if bottom_a <= top_b or bottom_b <= top_a:
        return False
        
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird: The bird object to check
        world_height: Total height of the game world
        
    Returns:
        True if bird hits top or bottom boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if top <= 0 or bottom >= world_height:
        return True
        
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has collided with a pipe.
    
    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: Total height of the game world
        
    Returns:
        True if bird collides with pipe, False otherwise
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect):
        return True
        
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect):
        return True
        
    return False
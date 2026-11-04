"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple


def bird_hits_boundary(bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The Bird instance to check
        world_height: The total height of the game world
        
    Returns:
        True if bird hits top or bottom boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird, pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.
    
    Args:
        bird: The Bird instance to check
        pipe: The Pipe instance to check against
        world_height: The total height of the game world
        
    Returns:
        True if bird collides with pipe, False otherwise
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's upper and lower body regions
    upper_region, lower_region = pipe.body_regions(world_height)
    
    # Check collision with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_region) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_region))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or 
        a_left >= b_right or 
        a_bottom <= b_top or 
        a_top >= b_bottom):
        return False
    
    # Rectangles overlap
    return True
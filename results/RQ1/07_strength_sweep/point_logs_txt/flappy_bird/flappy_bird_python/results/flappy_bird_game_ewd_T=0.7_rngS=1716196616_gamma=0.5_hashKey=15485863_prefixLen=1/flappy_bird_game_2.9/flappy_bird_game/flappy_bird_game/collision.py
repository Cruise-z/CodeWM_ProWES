"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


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
    """
    Check if the bird hits the top or bottom boundary.
    
    Args:
        bird: The bird object
        world_height: Total height of the game world
        
    Returns:
        True if bird hits boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird hits any part of the pipe.
    
    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Total height of the game world
        
    Returns:
        True if bird hits pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_bounds = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipe)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect(bird_bounds, upper_rect) or 
            rects_intersect(bird_bounds, lower_rect))
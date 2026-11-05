"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if bird hits the top or bottom boundary of the world."""
    bird_bounds = bird.bounds()
    top, bottom = bird_bounds[1], bird_bounds[3]
    
    # Bird hits top boundary if its top is above 0
    if top <= 0:
        return True
    
    # Bird hits bottom boundary if its bottom is below world height
    if bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if bird collides with the pipe (upper or lower body)."""
    bird_bounds = bird.bounds()
    bird_left, bird_top, bird_right, bird_bottom = bird_bounds
    
    # Get pipe body regions (upper and lower pipe rectangles)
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


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a: Rectangle as (left, top, right, bottom)
        b: Rectangle as (left, top, right, bottom)
        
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
    
    return True
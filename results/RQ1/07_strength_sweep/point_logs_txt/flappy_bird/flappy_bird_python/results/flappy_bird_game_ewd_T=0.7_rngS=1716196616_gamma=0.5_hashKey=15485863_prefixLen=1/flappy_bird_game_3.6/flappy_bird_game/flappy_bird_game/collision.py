"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if bird hits the top or bottom boundary of the world."""
    bird_bounds = bird.bounds()
    top, bottom = bird_bounds[1], bird_bounds[3]
    
    # Bird hits top boundary
    if top <= 0:
        return True
        
    # Bird hits bottom boundary
    if bottom >= world_height:
        return True
        
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if bird collides with pipe (upper or lower region)."""
    bird_bounds = bird.bounds()
    upper_pipe, lower_pipe = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect(bird_bounds, upper_pipe):
        return True
        
    # Check collision with lower pipe
    if rects_intersect(bird_bounds, lower_pipe):
        return True
        
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect."""
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or 
        a_left >= b_right or 
        a_bottom <= b_top or 
        a_top >= b_bottom):
        return False
        
    return True
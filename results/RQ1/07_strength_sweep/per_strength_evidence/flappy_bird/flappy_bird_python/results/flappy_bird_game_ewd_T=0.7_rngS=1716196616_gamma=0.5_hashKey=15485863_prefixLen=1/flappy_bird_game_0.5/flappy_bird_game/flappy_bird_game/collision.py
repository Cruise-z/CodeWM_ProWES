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
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The bird object
        world_height: Height of the game world
        
    Returns:
        True if bird hits boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    return (bird_bounds[1] < 0 or  # bird hits top boundary
            bird_bounds[3] > world_height)  # bird hits bottom boundary


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.
    
    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Height of the game world
        
    Returns:
        True if bird collides with pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    return (rects_intersect(bird_bounds, upper_rect) or 
            rects_intersect(bird_bounds, lower_rect))
"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The bird instance to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird hits a boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    bird_top = bird_bounds[1]
    bird_bottom = bird_bounds[3]
    
    # Check if bird hits top or bottom boundary
    return bird_top < 0 or bird_bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    Args:
        bird: The bird instance to check
        pipe: The pipe instance to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    pipe_upper_region, pipe_lower_region = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect(bird_bounds, pipe_upper_region) or 
            rects_intersect(bird_bounds, pipe_lower_region))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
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
        b_right <= a_left or 
        a_bottom <= b_top or 
        b_bottom <= a_top):
        return False
    
    # If we reach here, rectangles overlap
    return True
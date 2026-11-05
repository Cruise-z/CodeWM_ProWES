"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The bird object to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird hits either the top or bottom boundary, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    return bird_top < 0 or bird_bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with the pipe.
    
    This function checks collision against both the upper and lower pipe regions.
    
    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: The total height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    upper_pipe_rect, lower_pipe_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_pipe_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_pipe_rect):
        return True
    
    return False


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Each rectangle is represented as (left, top, right, bottom).
    
    Args:
        a: First rectangle
        b: Second rectangle
        
    Returns:
        True if the rectangles intersect, False otherwise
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
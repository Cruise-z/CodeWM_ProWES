"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The Bird instance to check
        world_height: Height of the game world

    Returns:
        True if bird hits boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    _, top, _, bottom = bird_bounds
    
    # Hit top boundary
    if top <= 0:
        return True
    
    # Hit bottom boundary
    if bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with the pipe.

    Args:
        bird: The Bird instance to check
        pipe: The Pipe instance to check against
        world_height: Height of the game world

    Returns:
        True if bird collides with pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    bird_left, bird_top, bird_right, bird_bottom = bird_bounds
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    
    # Check collision with upper pipe
    if rects_intersect(bird_bounds, upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect(bird_bounds, lower_rect):
        return True
    
    return False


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
    if a_right <= b_left or b_right <= a_left:
        return False
    
    if a_bottom <= b_top or b_bottom <= a_top:
        return False
    
    return True
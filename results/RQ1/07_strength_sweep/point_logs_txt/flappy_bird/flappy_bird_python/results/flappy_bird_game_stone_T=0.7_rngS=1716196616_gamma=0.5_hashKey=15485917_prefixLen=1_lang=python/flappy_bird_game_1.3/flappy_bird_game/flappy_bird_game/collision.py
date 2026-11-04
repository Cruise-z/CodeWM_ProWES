"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple


def bird_hits_boundary(bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundaries of the world.
    
    Args:
        bird: The Bird instance to check
        world_height: The total height of the game world
        
    Returns:
        True if the bird has hit a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird, pipe, world_height: int) -> bool:
    """
    Check if the bird has collided with a pipe.
    
    Args:
        bird: The Bird instance to check
        pipe: The Pipe instance to check against
        world_height: The total height of the game world
        
    Returns:
        True if the bird has collided with the pipe, False otherwise
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_width, upper_height = upper_rect
    lower_left, lower_top, lower_width, lower_height = lower_rect
    
    # Check collision with upper pipe
    upper_collision = rects_intersect(
        (bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
        (upper_left, upper_top, upper_width, upper_height)
    )
    
    # Check collision with lower pipe
    lower_collision = rects_intersect(
        (bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
        (lower_left, lower_top, lower_width, lower_height)
    )
    
    return upper_collision or lower_collision


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        a: First rectangle as (left, top, width, height)
        b: Second rectangle as (left, top, width, height)
        
    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_width, a_height = a
    b_left, b_top, b_width, b_height = b
    
    a_right = a_left + a_width
    a_bottom = a_top + a_height
    b_right = b_left + b_width
    b_bottom = b_top + b_height
    
    return (a_left < b_right and 
            a_right > b_left and 
            a_top < b_bottom and 
            a_bottom > b_top)
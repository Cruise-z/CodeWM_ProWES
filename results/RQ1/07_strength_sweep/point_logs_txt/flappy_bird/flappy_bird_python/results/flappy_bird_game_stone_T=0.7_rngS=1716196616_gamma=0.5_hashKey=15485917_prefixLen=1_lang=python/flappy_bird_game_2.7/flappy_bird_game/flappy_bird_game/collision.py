"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The bird instance to check
        world_height: Height of the game world
        
    Returns:
        True if bird hits boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    _, top, _, bottom = bird_bounds
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with the pipe.
    
    Args:
        bird: The bird instance to check
        pipe: The pipe instance to check
        world_height: Height of the game world
        
    Returns:
        True if bird hits pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    bird_left, bird_top, bird_right, bird_bottom = bird_bounds
    
    # Get pipe body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_rect
    lower_left, lower_top, lower_right, lower_bottom = lower_rect
    
    # Check if bird intersects with either pipe region
    return (rects_intersect(bird_bounds, upper_rect) or 
            rects_intersect(bird_bounds, lower_rect))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect_a: First rectangle as (left, top, right, bottom)
        rect_b: Second rectangle as (left, top, right, bottom)
        
    Returns:
        True if rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = rect_a
    left_b, top_b, right_b, bottom_b = rect_b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True
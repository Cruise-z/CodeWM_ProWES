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
        True if the bird hits a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if top <= 0 or bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with the pipe (upper or lower region).
    
    Args:
        bird: The bird object to check
        pipe: The pipe object to check against
        world_height: The total height of the game world
        
    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_region, lower_region = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_region
    lower_left, lower_top, lower_right, lower_bottom = lower_region
    
    # Check collision with upper pipe
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                        (upper_left, upper_top, upper_right, upper_bottom))):
        return True
    
    # Check collision with lower pipe
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                        (lower_left, lower_top, lower_right, lower_bottom))):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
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
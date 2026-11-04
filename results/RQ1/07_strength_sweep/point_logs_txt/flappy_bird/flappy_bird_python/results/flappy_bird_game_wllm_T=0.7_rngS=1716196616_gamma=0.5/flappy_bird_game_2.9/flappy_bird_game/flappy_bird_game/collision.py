"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple


def bird_hits_boundary(bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The Bird instance to check.
        world_height (int): Total height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird, pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    Args:
        bird: The Bird instance to check.
        pipe: The Pipe instance to check.
        world_height (int): Total height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions
    upper_region, lower_region = pipe.body_regions(world_height)
    upper_left, upper_top, upper_right, upper_bottom = upper_region
    lower_left, lower_top, lower_right, lower_bottom = lower_region
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                           (upper_left, upper_top, upper_right, upper_bottom)) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom),
                           (lower_left, lower_top, lower_right, lower_bottom)))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a (left, top, right, bottom).
        b (Tuple[float, float, float, float]): Rectangle b (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    left_a, top_a, right_a, bottom_a = a
    left_b, top_b, right_b, bottom_b = b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is to the left of b
        right_b <= left_a or  # b is to the left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True
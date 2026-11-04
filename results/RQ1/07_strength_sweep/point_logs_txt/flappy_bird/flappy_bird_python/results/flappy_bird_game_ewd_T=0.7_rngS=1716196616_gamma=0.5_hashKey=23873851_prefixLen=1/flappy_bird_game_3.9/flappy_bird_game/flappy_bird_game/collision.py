"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple


def bird_hits_boundary(bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird: The Bird object to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird, pipe, world_height: int) -> bool:
    """Check if the bird collides with any part of the pipe.
    
    Args:
        bird: The Bird object to check.
        pipe: The Pipe object to check against.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipe sections)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """Determine if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): First rectangle (left, top, right, bottom).
        rect_b (Tuple[float, float, float, float]): Second rectangle (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    a_left, a_top, a_right, a_bottom = rect_a
    b_left, b_top, b_right, b_bottom = rect_b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or 
        a_left >= b_right or 
        a_bottom <= b_top or 
        a_top >= b_bottom):
        return False
    
    # If none of the non-overlapping conditions are met, they must intersect
    return True
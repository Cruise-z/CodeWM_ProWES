"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries,
and bird and pipe obstacles.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundaries of the world.
    
    Args:
        bird (Bird): The bird object to check
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if the bird has hit a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower body).
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check against
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if the bird has hit the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe body
    return (rects_intersect((bird_left, bird_top, bird.right - bird_left, bird_bottom - bird_top),
                           upper_rect) or
            rects_intersect((bird_left, bird_top, bird.right - bird_left, bird_bottom - bird_top),
                           lower_rect))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): First rectangle as (left, top, width, height)
        b (Tuple[float, float, float, float]): Second rectangle as (left, top, width, height)
        
    Returns:
        bool: True if the rectangles intersect, False otherwise
    """
    left_a, top_a, width_a, height_a = a
    left_b, top_b, width_b, height_b = b
    
    # Calculate the right and bottom edges of each rectangle
    right_a = left_a + width_a
    bottom_a = top_a + height_a
    right_b = left_b + width_b
    bottom_b = top_b + height_b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or   # a is to the left of b
        right_b <= left_a or   # b is to the left of a
        bottom_a <= top_b or   # a is above b
        bottom_b <= top_a):    # b is above a
        return False
    
    # If we reach here, rectangles must intersect
    return True
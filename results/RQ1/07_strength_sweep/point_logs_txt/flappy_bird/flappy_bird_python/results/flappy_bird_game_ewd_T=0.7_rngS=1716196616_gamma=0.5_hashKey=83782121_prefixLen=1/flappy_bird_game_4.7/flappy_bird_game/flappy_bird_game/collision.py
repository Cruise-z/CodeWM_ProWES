"""
Collision detection module for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): The height of the game world.
        
    Returns:
        bool: True if the bird has hit a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower region).
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check against.
        world_height (int): The height of the game world.
        
    Returns:
        bool: True if the bird has hit the pipe, False otherwise.
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): First rectangle as (left, top, right, bottom).
        rect_b (Tuple[float, float, float, float]): Second rectangle as (left, top, right, bottom).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    left_a, top_a, right_a, bottom_a = rect_a
    left_b, top_b, right_b, bottom_b = rect_b
    
    # Check if rectangles don't intersect
    if (right_a <= left_b or  # rect_a is to the left of rect_b
        right_b <= left_a or  # rect_b is to the left of rect_a
        bottom_a <= top_b or  # rect_a is above rect_b
        bottom_b <= top_a):   # rect_b is above rect_a
        return False
    
    # If none of the non-intersection conditions are met, they intersect
    return True
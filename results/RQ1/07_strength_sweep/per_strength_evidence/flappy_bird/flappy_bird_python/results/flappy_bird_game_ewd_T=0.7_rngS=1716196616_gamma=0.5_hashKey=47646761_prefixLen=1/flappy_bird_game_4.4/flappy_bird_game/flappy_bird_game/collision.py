"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries,
and between bird and pipe components.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check
        world_height (int): Height of the game world
        
    Returns:
        bool: True if bird hits top or bottom boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top boundary
    if top <= 0:
        return True
    
    # Check if bird hits bottom boundary
    if bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has collided with the pipe.
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check against
        world_height (int): Height of the game world
        
    Returns:
        bool: True if bird collides with pipe, False otherwise
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[int, int, int, int]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): First rectangle (left, top, right, bottom)
        rect_b (Tuple[int, int, int, int]): Second rectangle (left, top, right, bottom)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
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
"""
Collision detection module for the Flappy Bird game.
This module contains pure functions for detecting collisions between
the bird and game boundaries or pipes.
"""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if bird hits a boundary, False otherwise
    """
    bird_top = bird.bounds()[1]
    bird_bottom = bird.bounds()[3]
    
    # Hit top boundary
    if bird_top <= 0:
        return True
    
    # Hit bottom boundary
    if bird_bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with the pipe.
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if bird collides with pipe, False otherwise
    """
    # Get bird bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), lower_rect):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): Rectangle A as (left, top, width, height)
        rect_b (Tuple[float, float, float, float]): Rectangle B as (left, top, width, height)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
    """
    left_a, top_a, width_a, height_a = rect_a
    left_b, top_b, width_b, height_b = rect_b
    
    right_a = left_a + width_a
    bottom_a = top_a + height_a
    right_b = left_b + width_b
    bottom_b = top_b + height_b
    
    # Check if rectangles don't overlap
    if right_a <= left_b or right_b <= left_a or bottom_a <= top_b or bottom_b <= top_a:
        return False
    
    return True
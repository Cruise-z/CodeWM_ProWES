"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between bird and boundaries,
and bird and pipe components.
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
        bool: True if bird hits boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit any part of the pipe (upper or lower section).
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check against
        world_height (int): Height of the game world
        
    Returns:
        bool: True if bird hits pipe, False otherwise
    """
    # Get bird bounds
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions (upper and lower rectangles)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect):
        return True
    
    # Check if bird intersects with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[int, int, int, int]) -> bool:
    """
    Check if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): Rectangle A (left, top, right, bottom)
        rect_b (Tuple[int, int, int, int]): Rectangle B (left, top, width, height)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
    """
    left_a, top_a, right_a, bottom_a = rect_a
    left_b, top_b, width_b, height_b = rect_b
    
    # Convert rect_b to (left, top, right, bottom) format
    right_b = left_b + width_b
    bottom_b = top_b + height_b
    
    # Check for intersection
    return (left_a < right_b and
            right_a > left_b and
            top_a < bottom_b and
            bottom_a > top_b)
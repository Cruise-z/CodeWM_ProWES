"""
Collision detection functions for the Flappy Bird game.
Contains pure functions for detecting collisions between the bird and
boundaries or pipes.
"""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if the bird has hit a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has hit the pipe (either upper or lower section).
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check against
        world_height (int): The total height of the game world
        
    Returns:
        bool: True if the bird has hit the pipe, False otherwise
    """
    # Get bird bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe body regions (upper and lower rectangles)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                       upper_rect):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                       lower_rect):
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
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True
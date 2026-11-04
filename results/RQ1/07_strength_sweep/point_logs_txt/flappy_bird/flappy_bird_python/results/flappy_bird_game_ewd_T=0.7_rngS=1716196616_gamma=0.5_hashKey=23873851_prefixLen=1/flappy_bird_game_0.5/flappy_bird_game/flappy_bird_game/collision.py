"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird has hit a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird has collided with a pipe.
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird has collided with the pipe, False otherwise.
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower sections)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe section
    return (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                           upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top),
                           lower_rect))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        rect_a (Tuple[float, float, float, float]): Rectangle A as (left, top, width, height).
        rect_b (Tuple[float, float, float, float]): Rectangle B as (left, top, width, height).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    left_a, top_a, width_a, height_a = rect_a
    left_b, top_b, width_b, height_b = rect_b
    
    right_a = left_a + width_a
    bottom_a = top_a + height_a
    right_b = left_b + width_b
    bottom_b = top_b + height_b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # rect_a is left of rect_b
        right_b <= left_a or  # rect_b is left of rect_a
        bottom_a <= top_b or  # rect_a is above rect_b
        bottom_b <= top_a):   # rect_b is above rect_a
        return False
    
    return True
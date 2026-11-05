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
    Check if the bird has hit the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird hits boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird has collided with a pipe.
    
    Args:
        bird (Bird): The bird object to check
        pipe (Pipe): The pipe object to check against
        world_height (int): Total height of the game world
        
    Returns:
        bool: True if bird collides with pipe, False otherwise
    """
    # Get bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get pipe's body regions (upper and lower pipe sections)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), lower_rect))


def rects_intersect(a: Tuple[float, float, float, float], 
                    b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a (left, top, width, height)
        b (Tuple[float, float, float, float]): Rectangle b (left, top, width, height)
        
    Returns:
        bool: True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_width, a_height = a
    b_left, b_top, b_width, b_height = b
    
    # Calculate right and bottom edges
    a_right = a_left + a_width
    a_bottom = a_top + a_height
    b_right = b_left + b_width
    b_bottom = b_top + b_height
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or  # a is left of b
        a_left >= b_right or  # a is right of b
        a_bottom <= b_top or  # a is above b
        a_top >= b_bottom):   # a is below b
        return False
    
    # Rectangles intersect
    return True
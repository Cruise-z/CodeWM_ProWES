"""Collision detection functions for Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.
    
    Args:
        bird (Bird): The bird object to check.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.
    
    Args:
        bird (Bird): The bird object to check.
        pipe (Pipe): The pipe object to check against.
        world_height (int): The total height of the game world.
        
    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    if not pipe.active:
        return False
        
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), upper_rect) or
            rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), lower_rect))


def rects_intersect(a: Tuple[float, float, float, float], b: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles intersect.
    
    Args:
        a (Tuple[float, float, float, float]): Rectangle a as (x, y, width, height).
        b (Tuple[float, float, float, float]): Rectangle b as (x, y, width, height).
        
    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    # Unpack rectangle coordinates
    ax, ay, aw, ah = a
    bx, by, bw, bh = b
    
    # Check if rectangles don't overlap
    if (ax + aw <= bx or  # a is left of b
        bx + bw <= ax or  # b is left of a
        ay + ah <= by or  # a is above b
        by + bh <= ay):   # b is above a
        return False
        
    return True
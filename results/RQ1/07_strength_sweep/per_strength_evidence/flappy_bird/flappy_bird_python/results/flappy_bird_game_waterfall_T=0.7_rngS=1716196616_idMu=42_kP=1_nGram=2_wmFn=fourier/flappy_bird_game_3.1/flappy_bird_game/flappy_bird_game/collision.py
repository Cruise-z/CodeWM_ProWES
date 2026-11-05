"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from .bird import Bird
from .pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundaries of the world.

    Args:
        bird: The bird instance to check
        world_height: Total height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    left, top, right, bottom = bird.bounds()
    return top <= 0 or bottom >= world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: The bird instance to check
        pipe: The pipe instance to check against
        world_height: Total height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    # Get the bird's bounding box
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Get the pipe's body regions (upper and lower pipes)
    upper_pipe_rect, lower_pipe_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    return (rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), 
                           upper_pipe_rect) or
            rects_intersect((bird_left, bird_top, bird_right - bird_left, bird_bottom - bird_top), 
                           lower_pipe_rect))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

    Args:
        rect_a: First rectangle as (x, y, width, height)
        rect_b: Second rectangle as (x, y, width, height)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    # Unpack rectangle coordinates
    ax, ay, aw, ah = rect_a
    bx, by, bw, bh = rect_b
    
    # Check if rectangles don't overlap
    if (ax + aw <= bx or  # a is left of b
        bx + bw <= ax or  # b is left of a
        ay + ah <= by or  # a is above b
        by + bh <= ay):   # b is above a
        return False
    
    return True
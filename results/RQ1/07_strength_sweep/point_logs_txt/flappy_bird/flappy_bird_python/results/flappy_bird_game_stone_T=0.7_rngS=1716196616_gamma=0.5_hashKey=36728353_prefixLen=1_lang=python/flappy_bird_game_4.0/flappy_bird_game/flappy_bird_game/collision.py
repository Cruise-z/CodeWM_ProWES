"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple


def bird_hits_boundary(bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The Bird instance to check
        world_height: Height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    bird_bounds = bird.bounds()
    top = bird_bounds[1]
    bottom = bird_bounds[3]
    
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird, pipe, world_height: int) -> bool:
    """
    Check if the bird collides with the pipe.

    Args:
        bird: The Bird instance to check
        pipe: The Pipe instance to check
        world_height: Height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    bird_bounds = bird.bounds()
    upper_pipe_rect, lower_pipe_rect = pipe.body_regions(world_height)
    
    # Check collision with either pipe region
    return (rects_intersect(bird_bounds, upper_pipe_rect) or 
            rects_intersect(bird_bounds, lower_pipe_rect))


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

    Args:
        rect_a: First rectangle as (left, top, right, bottom)
        rect_b: Second rectangle as (left, top, right, bottom)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = rect_a
    b_left, b_top, b_right, b_bottom = rect_b
    
    # Check if rectangles don't overlap
    if (a_right <= b_left or 
        a_left >= b_right or 
        a_bottom <= b_top or 
        a_top >= b_bottom):
        return False
    
    # If we reach here, they intersect
    return True
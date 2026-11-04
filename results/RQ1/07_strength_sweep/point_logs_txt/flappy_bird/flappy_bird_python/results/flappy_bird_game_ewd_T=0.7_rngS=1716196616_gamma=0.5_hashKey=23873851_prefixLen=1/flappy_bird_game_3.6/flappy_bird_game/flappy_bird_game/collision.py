"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple


def bird_hits_boundary(bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The Bird instance to check
        world_height: The total height of the game world

    Returns:
        True if the bird hits a boundary, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird hits top boundary
    if bird_top <= 0:
        return True
    
    # Check if bird hits bottom boundary
    if bird_bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird, pipe, world_height: int) -> bool:
    """
    Check if the bird collides with a pipe.

    Args:
        bird: The Bird instance to check
        pipe: The Pipe instance to check against
        world_height: The total height of the game world

    Returns:
        True if the bird collides with the pipe, False otherwise
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    upper_pipe_region, lower_pipe_region = pipe.body_regions(world_height)
    
    # Check collision with upper pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_pipe_region):
        return True
    
    # Check collision with lower pipe
    if rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_pipe_region):
        return True
    
    return False


def rects_intersect(rect_a: Tuple[float, float, float, float], 
                   rect_b: Tuple[float, float, float, float]) -> bool:
    """
    Determine if two rectangles intersect.

    Args:
        rect_a: First rectangle as (left, top, right, bottom)
        rect_b: Second rectangle as (left, top, right, bottom)

    Returns:
        True if the rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = rect_a
    b_left, b_top, b_right, b_bottom = rect_b
    
    # Check if rectangles don't overlap
    if a_right <= b_left or b_right <= a_left:
        return False
    
    if a_bottom <= b_top or b_bottom <= a_top:
        return False
    
    return True
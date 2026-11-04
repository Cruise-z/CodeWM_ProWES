"""Collision detection functions for the Flappy Bird game."""

from typing import Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """
    Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird: The bird object
        world_height: Height of the game world

    Returns:
        True if bird hits boundary, False otherwise
    """
    bird_bounds = Bird.bounds(bird)
    top = bird_bounds[1]
    bottom = bird_bounds[3]
    
    return top < 0 or bottom > world_height


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """
    Check if the bird collides with the pipe.

    Args:
        bird: The bird object
        pipe: The pipe object
        world_height: Height of the game world

    Returns:
        True if bird collides with pipe, False otherwise
    """
    bird_bounds = Bird.bounds(bird)
    upper_pipe_rect, lower_pipe_rect = Pipe.body_regions(pipe, world_height)
    
    return (rects_intersect(bird_bounds, upper_pipe_rect) or 
            rects_intersect(bird_bounds, lower_pipe_rect))


def rects_intersect(a: Tuple[float, float, float, float], 
                   b: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles intersect.

    Args:
        a: First rectangle as (left, top, right, bottom)
        b: Second rectangle as (left, top, right, bottom)

    Returns:
        True if rectangles intersect, False otherwise
    """
    a_left, a_top, a_right, a_bottom = a
    b_left, b_top, b_right, b_bottom = b
    
    return (a_left < b_right and 
            a_right > b_left and 
            a_top < b_bottom and 
            a_bottom > b_top)
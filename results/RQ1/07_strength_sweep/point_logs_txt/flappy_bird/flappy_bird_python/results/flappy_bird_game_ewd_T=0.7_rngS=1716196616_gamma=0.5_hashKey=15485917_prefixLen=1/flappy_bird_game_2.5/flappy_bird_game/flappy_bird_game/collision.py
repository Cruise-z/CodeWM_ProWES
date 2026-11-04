"""Collision detection functions for the Flappy Bird game."""

from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe


def bird_hits_boundary(bird: Bird, world_height: int) -> bool:
    """Check if the bird hits the top or bottom boundary of the world.

    Args:
        bird (Bird): The bird entity to check.
        world_height (int): The total height of the game world.

    Returns:
        bool: True if the bird hits a boundary, False otherwise.
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    
    # Check if bird hits top or bottom boundary
    if bird_top <= 0 or bird_bottom >= world_height:
        return True
    
    return False


def bird_hits_pipe(bird: Bird, pipe: Pipe, world_height: int) -> bool:
    """Check if the bird collides with a pipe.

    Args:
        bird (Bird): The bird entity to check.
        pipe (Pipe): The pipe entity to check.
        world_height (int): The total height of the game world.

    Returns:
        bool: True if the bird collides with the pipe, False otherwise.
    """
    bird_left, bird_top, bird_right, bird_bottom = bird.bounds()
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Check if bird intersects with either pipe region
    if (rects_intersect((bird_left, bird_top, bird_right, bird_bottom), upper_rect) or
        rects_intersect((bird_left, bird_top, bird_right, bird_bottom), lower_rect)):
        return True
    
    return False


def rects_intersect(rect_a: tuple, rect_b: tuple) -> bool:
    """Check if two rectangles intersect.

    Args:
        rect_a (tuple): The first rectangle as (left, top, right, bottom).
        rect_b (tuple): The second rectangle as (left, top, right, bottom).

    Returns:
        bool: True if the rectangles intersect, False otherwise.
    """
    left_a, top_a, right_a, bottom_a = rect_a
    left_b, top_b, right_b, bottom_b = rect_b
    
    # Check if rectangles don't overlap
    if (right_a <= left_b or  # a is left of b
        right_b <= left_a or  # b is left of a
        bottom_a <= top_b or  # a is above b
        bottom_b <= top_a):   # b is above a
        return False
    
    return True
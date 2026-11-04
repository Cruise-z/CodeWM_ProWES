"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities, such as the ball and bricks, without any side effects
or game state modification.
"""

from typing import Tuple


def check_collision(ball_x: float, ball_y: float, ball_radius: float,
                    brick_x: float, brick_y: float, brick_width: float, brick_height: float) -> bool:
    """
    Check if a ball collides with a brick using axis-aligned bounding box (AABB) collision detection.

    Args:
        ball_x: X-coordinate of the ball center
        ball_y: Y-coordinate of the ball center
        ball_radius: Radius of the ball
        brick_x: X-coordinate of the brick's top-left corner
        brick_y: Y-coordinate of the brick's top-left corner
        brick_width: Width of the brick
        brick_height: Height of the brick

    Returns:
        True if collision occurs, False otherwise
    """
    # Calculate the closest point on the brick to the ball
    closest_x = max(brick_x, min(ball_x, brick_x + brick_width))
    closest_y = max(brick_y, min(ball_y, brick_y + brick_height))

    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y

    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) <= (ball_radius ** 2)
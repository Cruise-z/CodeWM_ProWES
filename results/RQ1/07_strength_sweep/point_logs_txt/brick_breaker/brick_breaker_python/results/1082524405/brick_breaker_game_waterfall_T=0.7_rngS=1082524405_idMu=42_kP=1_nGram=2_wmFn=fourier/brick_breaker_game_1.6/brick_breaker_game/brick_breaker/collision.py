"""
Collision detection module for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
such as the ball and paddle, or ball and bricks.
"""

from typing import Union


def check_collision(
    ball_x: float,
    ball_y: float,
    ball_radius: float,
    obj_x: float,
    obj_y: float,
    obj_width: float,
    obj_height: float
) -> bool:
    """
    Check if a ball collides with a rectangular object.

    This function implements a simple collision detection algorithm that
    checks if a circular ball intersects with a rectangular object.

    Args:
        ball_x (float): X-coordinate of the ball's center.
        ball_y (float): Y-coordinate of the ball's center.
        ball_radius (float): Radius of the ball.
        obj_x (float): X-coordinate of the object's top-left corner.
        obj_y (float): Y-coordinate of the object's top-left corner.
        obj_width (float): Width of the object.
        obj_height (float): Height of the object.

    Returns:
        bool: True if collision occurs, False otherwise.
    """
    # Find the closest point on the rectangle to the circle
    closest_x = max(obj_x, min(ball_x, obj_x + obj_width))
    closest_y = max(obj_y, min(ball_y, obj_y + obj_height))

    # Calculate the distance between the circle's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y

    # If the distance is less than the circle's radius, an intersection occurs
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared <= (ball_radius ** 2)
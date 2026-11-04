"""
Collision detection module for the Brick Breaker game.

This module provides pure collision detection functions used to determine
when game objects intersect with each other.
"""

from typing import Union


def check_collision(ball_x: float, ball_y: float, ball_radius: float,
                    obj_x: float, obj_y: float, obj_width: float, 
                    obj_height: float) -> bool:
    """
    Check if a ball collides with a rectangular object.

    This function determines if a circular ball intersects with a rectangular
    object by checking the distance from the ball's center to the closest point
    on the rectangle's boundary.

    Args:
        ball_x (float): X coordinate of the ball's center.
        ball_y (float): Y coordinate of the ball's center.
        ball_radius (float): Radius of the ball.
        obj_x (float): X coordinate of the object's center.
        obj_y (float): Y coordinate of the object's center.
        obj_width (float): Width of the object.
        obj_height (float): Height of the object.

    Returns:
        bool: True if the ball and object are colliding, False otherwise.
    """
    # Calculate the half-width and half-height of the object
    half_width = obj_width / 2
    half_height = obj_height / 2
    
    # Calculate the closest point on the object to the ball
    closest_x = max(obj_x - half_width, min(ball_x, obj_x + half_width))
    closest_y = max(obj_y - half_height, min(ball_y, obj_y + half_height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y
    
    # Check if the distance is less than or equal to the ball's radius
    distance_squared = distance_x**2 + distance_y**2
    return distance_squared <= ball_radius**2


def check_ball_paddle_collision(ball: object, paddle: object) -> bool:
    """
    Check if a ball collides with a paddle.

    This is a convenience function that uses the generic collision detection
    function with the paddle's properties.

    Args:
        ball (object): The ball object with x, y, and radius attributes.
        paddle (object): The paddle object with x, y, width, and height attributes.

    Returns:
        bool: True if the ball and paddle are colliding, False otherwise.
    """
    return check_collision(
        ball.x, ball.y, ball.radius,
        paddle.x, paddle.y, paddle.width, paddle.height
    )


def check_ball_brick_collision(ball: object, brick: object) -> bool:
    """
    Check if a ball collides with a brick.

    This is a convenience function that uses the generic collision detection
    function with the brick's properties.

    Args:
        ball (object): The ball object with x, y, and radius attributes.
        brick (object): The brick object with x, y, width, and height attributes.

    Returns:
        bool: True if the ball and brick are colliding, False otherwise.
    """
    return check_collision(
        ball.x, ball.y, ball.radius,
        brick.x, brick.y, brick.width, brick.height
    )
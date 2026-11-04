"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used to determine
interactions between game entities like balls, paddles, and bricks.
"""

from typing import Union


def check_collision(ball_x: float, ball_y: float, ball_radius: float,
                   obj_x: float, obj_y: float, obj_width: float, obj_height: float) -> bool:
    """
    Check if a ball collides with a rectangular object.
    
    This function implements axis-aligned bounding box (AABB) collision detection
    between a circular ball and a rectangular object.
    
    Args:
        ball_x (float): X coordinate of the ball's center.
        ball_y (float): Y coordinate of the ball's center.
        ball_radius (float): Radius of the ball.
        obj_x (float): X coordinate of the object's top-left corner.
        obj_y (float): Y coordinate of the object's top-left corner.
        obj_width (float): Width of the object.
        obj_height (float): Height of the object.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    # Find the closest point on the rectangle to the ball
    closest_x = max(obj_x, min(ball_x, obj_x + obj_width))
    closest_y = max(obj_y, min(ball_y, obj_y + obj_height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) <= (ball_radius ** 2)


def check_paddle_collision(ball_x: float, ball_y: float, ball_radius: float,
                          paddle_x: float, paddle_y: float, paddle_width: float, 
                          paddle_height: float) -> bool:
    """
    Check if a ball collides with the paddle.
    
    This is a specialized version of check_collision for paddle detection.
    
    Args:
        ball_x (float): X coordinate of the ball's center.
        ball_y (float): Y coordinate of the ball's center.
        ball_radius (float): Radius of the ball.
        paddle_x (float): X coordinate of the paddle's top-left corner.
        paddle_y (float): Y coordinate of the paddle's top-left corner.
        paddle_width (float): Width of the paddle.
        paddle_height (float): Height of the paddle.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return check_collision(ball_x, ball_y, ball_radius,
                         paddle_x, paddle_y, paddle_width, paddle_height)


def check_brick_collision(ball_x: float, ball_y: float, ball_radius: float,
                         brick_x: float, brick_y: float, brick_width: float, 
                         brick_height: float) -> bool:
    """
    Check if a ball collides with a brick.
    
    This is a specialized version of check_collision for brick detection.
    
    Args:
        ball_x (float): X coordinate of the ball's center.
        ball_y (float): Y coordinate of the ball's center.
        ball_radius (float): Radius of the ball.
        brick_x (float): X coordinate of the brick's top-left corner.
        brick_y (float): Y coordinate of the brick's top-left corner.
        brick_width (float): Width of the brick.
        brick_height (float): Height of the brick.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return check_collision(ball_x, ball_y, ball_radius,
                         brick_x, brick_y, brick_width, brick_height)
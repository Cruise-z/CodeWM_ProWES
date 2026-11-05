"""
Collision detection rules for the Brick Breaker game.

This module provides pure collision detection functions used to determine
when game entities interact with each other.
"""

from typing import Tuple


def check_collision(ball_x: float, ball_y: float, ball_radius: float,
                    rect_x: float, rect_y: float, rect_width: float, rect_height: float) -> bool:
    """
    Check if a ball collides with a rectangular object.
    
    This function implements circle-rectangle collision detection using
    the separating axis theorem approach. It determines if the ball's
    circular boundary intersects with the rectangular boundary.
    
    Args:
        ball_x (float): X coordinate of the ball's center.
        ball_y (float): Y coordinate of the ball's center.
        ball_radius (float): Radius of the ball.
        rect_x (float): X coordinate of the rectangle's top-left corner.
        rect_y (float): Y coordinate of the rectangle's top-left corner.
        rect_width (float): Width of the rectangle.
        rect_height (float): Height of the rectangle.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    # Find the closest point on the rectangle to the ball's center
    closest_x = max(rect_x, min(ball_x, rect_x + rect_width))
    closest_y = max(rect_y, min(ball_y, rect_y + rect_height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared <= (ball_radius ** 2)
"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities without side effects.
"""

from typing import Tuple


def check_collision(ball_x: float, ball_y: float, ball_radius: float,
                   brick_x: float, brick_y: float, brick_width: float, brick_height: float) -> bool:
    """
    Check if a ball collides with a brick.
    
    This function implements a simple circle-rectangle collision detection algorithm.
    
    Args:
        ball_x: X-coordinate of the ball center
        ball_y: Y-coordinate of the ball center
        ball_radius: Radius of the ball
        brick_x: X-coordinate of the brick's top-left corner
        brick_y: Y-coordinate of the brick's top-left corner
        brick_width: Width of the brick
        brick_height: Height of the brick
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Find the closest point on the brick to the ball
    closest_x = max(brick_x, min(ball_x, brick_x + brick_width))
    closest_y = max(brick_y, min(ball_y, brick_y + brick_height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball_radius ** 2)


def check_paddle_collision(ball_x: float, ball_y: float, ball_radius: float,
                         paddle_x: float, paddle_y: float, paddle_width: float, paddle_height: float) -> bool:
    """
    Check if a ball collides with the paddle.
    
    Args:
        ball_x: X-coordinate of the ball center
        ball_y: Y-coordinate of the ball center
        ball_radius: Radius of the ball
        paddle_x: X-coordinate of the paddle's top-left corner
        paddle_y: Y-coordinate of the paddle's top-left corner
        paddle_width: Width of the paddle
        paddle_height: Height of the paddle
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Find the closest point on the paddle to the ball
    closest_x = max(paddle_x, min(ball_x, paddle_x + paddle_width))
    closest_y = max(paddle_y, min(ball_y, paddle_y + paddle_height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball_radius ** 2)


def check_wall_collision(ball_x: float, ball_y: float, ball_radius: float,
                        screen_width: int, screen_height: int) -> Tuple[bool, bool]:
    """
    Check if a ball collides with the screen walls.
    
    Args:
        ball_x: X-coordinate of the ball center
        ball_y: Y-coordinate of the ball center
        ball_radius: Radius of the ball
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        Tuple[bool, bool]: (hit_left_or_right, hit_top_or_bottom)
    """
    # Check for collision with left/right walls
    hit_horizontal = (ball_x - ball_radius <= 0) or (ball_x + ball_radius >= screen_width)
    
    # Check for collision with top/bottom walls
    hit_vertical = (ball_y - ball_radius <= 0) or (ball_y + ball_radius >= screen_height)
    
    return (hit_horizontal, hit_vertical)
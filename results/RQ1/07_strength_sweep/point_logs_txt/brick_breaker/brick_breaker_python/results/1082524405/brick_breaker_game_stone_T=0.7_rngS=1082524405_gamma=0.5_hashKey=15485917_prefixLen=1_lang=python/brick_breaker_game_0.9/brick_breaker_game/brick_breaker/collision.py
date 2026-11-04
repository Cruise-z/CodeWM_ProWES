"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities.
"""

from typing import Union


def check_collision(ball_x: float, ball_y: float, ball_radius: float,
                   rect_x: float, rect_y: float, rect_width: float, rect_height: float) -> bool:
    """
    Check if a ball collides with a rectangular object.
    
    This function implements axis-aligned bounding box (AABB) collision detection
    between a circular ball and a rectangular object.
    
    Args:
        ball_x (float): X-coordinate of the ball center.
        ball_y (float): Y-coordinate of the ball center.
        ball_radius (float): Radius of the ball.
        rect_x (float): X-coordinate of the rectangle's top-left corner.
        rect_y (float): Y-coordinate of the rectangle's top-left corner.
        rect_width (float): Width of the rectangle.
        rect_height (float): Height of the rectangle.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    # Find the closest point on the rectangle to the ball
    closest_x = max(rect_x, min(ball_x, rect_x + rect_width))
    closest_y = max(rect_y, min(ball_y, rect_y + rect_height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared <= (ball_radius ** 2)


def ball_paddle_collision(ball_x: float, ball_y: float, ball_radius: float,
                        paddle_x: float, paddle_y: float, paddle_width: float, paddle_height: float) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball_x (float): X-coordinate of the ball center.
        ball_y (float): Y-coordinate of the ball center.
        ball_radius (float): Radius of the ball.
        paddle_x (float): X-coordinate of the paddle's top-left corner.
        paddle_y (float): Y-coordinate of the paddle's top-left corner.
        paddle_width (float): Width of the paddle.
        paddle_height (float): Height of the paddle.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return check_collision(ball_x, ball_y, ball_radius,
                         paddle_x, paddle_y, paddle_width, paddle_height)


def ball_wall_collision(ball_x: float, ball_y: float, ball_radius: float,
                       screen_width: float, screen_height: float) -> dict:
    """
    Check if the ball collides with the screen walls.
    
    Args:
        ball_x (float): X-coordinate of the ball center.
        ball_y (float): Y-coordinate of the ball center.
        ball_radius (float): Radius of the ball.
        screen_width (float): Width of the game screen.
        screen_height (float): Height of the game screen.
        
    Returns:
        dict: A dictionary indicating which walls were hit ('left', 'right', 'top', 'bottom').
    """
    collisions = {}
    
    # Check left wall
    if ball_x - ball_radius <= 0:
        collisions['left'] = True
    
    # Check right wall
    if ball_x + ball_radius >= screen_width:
        collisions['right'] = True
    
    # Check top wall
    if ball_y - ball_radius <= 0:
        collisions['top'] = True
    
    # Check bottom wall (considered a loss condition)
    if ball_y + ball_radius >= screen_height:
        collisions['bottom'] = True
        
    return collisions


def ball_brick_collision(ball_x: float, ball_y: float, ball_radius: float,
                        brick_x: float, brick_y: float, brick_width: float, brick_height: float) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball_x (float): X-coordinate of the ball center.
        ball_y (float): Y-coordinate of the ball center.
        ball_radius (float): Radius of the ball.
        brick_x (float): X-coordinate of the brick's top-left corner.
        brick_y (float): Y-coordinate of the brick's top-left corner.
        brick_width (float): Width of the brick.
        brick_height (float): Height of the brick.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return check_collision(ball_x, ball_y, ball_radius,
                         brick_x, brick_y, brick_width, brick_height)
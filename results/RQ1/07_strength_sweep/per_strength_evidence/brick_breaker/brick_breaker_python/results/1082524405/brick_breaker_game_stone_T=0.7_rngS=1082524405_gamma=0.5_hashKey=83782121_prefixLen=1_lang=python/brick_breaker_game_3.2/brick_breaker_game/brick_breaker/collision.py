"""
Collision detection and response rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game
to determine interactions between game objects.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if a ball collides with a brick.
    
    This function implements axis-aligned bounding box (AABB) collision
    detection between the ball and the brick.
    
    Args:
        ball (Ball): The ball object to check collision for.
        brick (Brick): The brick object to check collision with.
        
    Returns:
        bool: True if the ball and brick are colliding, False otherwise.
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get brick bounds
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (ball_left < brick_right and
            ball_right > brick_left and
            ball_top < brick_bottom and
            ball_bottom > brick_top)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if a ball collides with the paddle.
    
    This function implements axis-aligned bounding box (AABB) collision
    detection between the ball and the paddle.
    
    Args:
        ball (Ball): The ball object to check collision for.
        paddle (Paddle): The paddle object to check collision with.
        
    Returns:
        bool: True if the ball and paddle are colliding, False otherwise.
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get paddle bounds
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (ball_left < paddle_right and
            ball_right > paddle_left and
            ball_top < paddle_bottom and
            ball_bottom > paddle_top)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between a ball and a brick.
    
    This function updates the ball's direction when it hits a brick,
    and marks the brick as destroyed.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        brick (Brick): The brick object involved in the collision.
    """
    # Destroy the brick
    brick.destroy()
    
    # For simplicity, we'll just bounce the ball vertically
    # In a more complex implementation, this could depend on where
    # the ball hit the brick
    ball.bounce(vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between a ball and the paddle.
    
    This function updates the ball's direction when it hits the paddle.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        paddle (Paddle): The paddle object involved in the collision.
    """
    # Get the ball's position
    ball_x, ball_y = ball.get_position()
    
    # Get the paddle's bounds
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Determine which side of the paddle was hit
    # Calculate distances to each edge
    distance_to_top = abs(ball_y - paddle_top)
    distance_to_bottom = abs(ball_y - paddle_bottom)
    distance_to_left = abs(ball_x - paddle_left)
    distance_to_right = abs(ball_x - paddle_right)
    
    # Find the minimum distance
    min_distance = min(distance_to_top, distance_to_bottom, distance_to_left, distance_to_right)
    
    # Bounce based on which side was hit
    if min_distance == distance_to_top or min_distance == distance_to_bottom:
        # Vertical bounce (top or bottom)
        ball.bounce(vertical=True)
    else:
        # Horizontal bounce (side)
        ball.bounce(horizontal=True)
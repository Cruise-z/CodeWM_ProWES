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
    # In a more complex implementation, we might want to calculate
    # the exact bounce angle based on where the ball hit the brick
    ball.bounce(vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between a ball and the paddle.
    
    This function updates the ball's direction when it hits the paddle.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        paddle (Paddle): The paddle object involved in the collision.
    """
    # Calculate the relative contact point on the paddle
    # from -1.0 (left edge) to 1.0 (right edge)
    paddle_center_x = paddle.x + paddle.width / 2
    ball_relative_x = (ball.x - paddle_center_x) / (paddle.width / 2)
    
    # Adjust bounce angle based on where the ball hit the paddle
    # Values between -1.0 and 1.0
    angle_adjustment = ball_relative_x * 0.8  # Limit the maximum angle
    
    # Calculate new angle (in radians)
    # We assume the original angle was downward (around π radians)
    original_angle = ball.angle
    new_angle = original_angle + angle_adjustment
    
    # Update ball velocity with new angle
    ball.set_velocity(
        ball.speed * math.cos(new_angle),
        ball.speed * math.sin(new_angle)
    )
    
    # Make sure the ball moves upward after hitting the paddle
    if ball.get_velocity()[1] > 0:
        ball.set_velocity(ball.get_velocity()[0], -abs(ball.get_velocity()[1]))
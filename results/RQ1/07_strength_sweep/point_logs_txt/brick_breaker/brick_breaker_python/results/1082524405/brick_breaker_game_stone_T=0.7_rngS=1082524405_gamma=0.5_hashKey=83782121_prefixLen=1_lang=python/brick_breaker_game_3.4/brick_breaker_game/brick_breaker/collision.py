"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact with each other, such as ball-brick collisions or ball-paddle collisions.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    This function determines if the ball intersects with the brick's bounding box.
    
    Args:
        ball (Ball): The ball object to check collision for.
        brick (Brick): The brick object to check collision with.
        
    Returns:
        bool: True if the ball and brick are colliding, False otherwise.
    """
    # Get ball and brick boundaries
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (ball_left < brick_right and 
            ball_right > brick_left and 
            ball_top < brick_bottom and 
            ball_bottom > brick_top)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    This function determines if the ball intersects with the paddle's bounding box.
    
    Args:
        ball (Ball): The ball object to check collision for.
        paddle (Paddle): The paddle object to check collision with.
        
    Returns:
        bool: True if the ball and paddle are colliding, False otherwise.
    """
    # Get ball boundaries
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get paddle boundaries
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (ball_left < paddle_right and 
            ball_right > paddle_left and 
            ball_top < paddle_bottom and 
            ball_bottom > paddle_top)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between ball and brick.
    
    This function updates the ball's direction when it hits a brick.
    The ball bounces off the brick based on which side was hit.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        brick (Brick): The brick object involved in the collision.
    """
    # Calculate center positions
    ball_center_x = ball.x
    ball_center_y = ball.y
    brick_center_x = brick.x + brick.width / 2
    brick_center_y = brick.y + brick.height / 2
    
    # Calculate relative positions
    dx = ball_center_x - brick_center_x
    dy = ball_center_y - brick_center_y
    
    # Determine which side was hit based on relative positions
    # If the ball hit the brick from the left or right
    if abs(dx) > abs(dy):
        # Hit from left or right
        ball.bounce(horizontal=True)
    else:
        # Hit from top or bottom
        ball.bounce(vertical=True)
    
    # Destroy the brick
    brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.
    
    This function updates the ball's direction when it hits the paddle.
    The ball bounces off the paddle based on where it hit.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        paddle (Paddle): The paddle object involved in the collision.
    """
    # Calculate the relative position of the ball to the paddle
    # Get the center of the ball
    ball_center_x = ball.x
    # Get the center of the paddle
    paddle_center_x = paddle.x + paddle.width / 2
    
    # Calculate the relative position of the ball to the paddle center
    relative_x = (ball_center_x - paddle_center_x) / (paddle.width / 2)
    
    # Adjust bounce angle based on where the ball hit the paddle
    # Normalize to -1 to 1 range
    if relative_x < -1:
        relative_x = -1
    elif relative_x > 1:
        relative_x = 1
    
    # Change the ball's vertical direction
    ball.bounce(vertical=True)
    
    # Change the horizontal direction based on where it hit
    ball.velocity_x = relative_x * ball.speed
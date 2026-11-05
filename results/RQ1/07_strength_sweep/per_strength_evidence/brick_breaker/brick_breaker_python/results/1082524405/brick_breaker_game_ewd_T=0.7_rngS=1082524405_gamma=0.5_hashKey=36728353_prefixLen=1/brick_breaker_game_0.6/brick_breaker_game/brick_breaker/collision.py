"""
Collision detection and response for the Brick Breaker game.

This module provides pure collision rules used by the game logic
to detect collisions between entities and respond appropriately.
"""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    if brick.destroyed:
        return False
    return ball.rect.colliderect(brick.rect)


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.
    
    This function modifies the ball's direction based on which side of the brick was hit.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
    """
    # Get the rectangles for easier comparison
    ball_rect = ball.rect
    brick_rect = brick.rect
    
    # Calculate overlap on both axes
    dx = ball_rect.centerx - brick_rect.centerx
    dy = ball_rect.centery - brick_rect.centery
    
    # Determine which side was hit based on the overlap
    if abs(dx) > abs(dy):
        # Horizontal collision (left or right side)
        ball.bounce(horizontal=True)
    else:
        # Vertical collision (top or bottom side)
        ball.bounce(vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    This function modifies the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Calculate the relative position of the ball on the paddle (from -1 to 1)
    # where -1 is the left edge and 1 is the right edge
    relative_x = (ball.rect.centerx - paddle.rect.centerx) / (paddle.rect.width / 2)
    
    # Adjust the ball's vertical direction based on where it hits the paddle
    # and invert the vertical direction to make it bounce upward
    ball.bounce(vertical=True)
    
    # Modify horizontal direction based on where the ball hits the paddle
    # This creates a more dynamic gameplay experience
    ball.dx = relative_x * 5.0
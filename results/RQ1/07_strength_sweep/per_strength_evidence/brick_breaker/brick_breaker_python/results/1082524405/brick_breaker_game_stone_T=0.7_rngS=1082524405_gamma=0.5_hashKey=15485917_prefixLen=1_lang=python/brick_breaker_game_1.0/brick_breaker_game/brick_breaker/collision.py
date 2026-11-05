"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game entities collide with each other.
    
    Args:
        entity1: First game entity (Ball, Paddle, or Brick).
        entity2: Second game entity (Ball, Paddle, or Brick).
        
    Returns:
        bool: True if the entities collide, False otherwise.
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's trajectory when it collides with the paddle.
    
    Args:
        ball: The ball entity.
        paddle: The paddle entity.
    """
    # Reverse vertical direction when ball hits paddle
    ball.bounce(vertical=True)
    
    # Add some horizontal movement based on where the ball hits the paddle
    # Calculate relative position of ball to paddle center (-1 to 1)
    relative_intersect_x = (paddle.x - ball.x) / (paddle.width / 2)
    
    # Adjust bounce angle based on hit position
    ball.speed_x = -relative_intersect_x * 5.0


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function modifies the ball's trajectory and marks the brick as destroyed
    when the ball collides with a brick.
    
    Args:
        ball: The ball entity.
        brick: The brick entity.
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Determine bounce direction based on which side was hit
    # Get centers of both entities
    ball_center_x = ball.x
    ball_center_y = ball.y
    brick_center_x = brick.x
    brick_center_y = brick.y
    
    # Calculate overlap on both axes
    overlap_x = abs(ball_center_x - brick_center_x)
    overlap_y = abs(ball_center_y - brick_center_y)
    
    # Determine which axis had less overlap
    if overlap_x > overlap_y:
        # Horizontal collision
        ball.bounce(horizontal=True)
    else:
        # Vertical collision
        ball.bounce(vertical=True)
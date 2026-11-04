"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.
    
    This function modifies the ball's direction based on which side of the
    brick was hit, and marks the brick as destroyed.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
    """
    if not brick.destroyed:
        # Determine which side of the brick was hit
        # Get the intersection rectangle
        intersection = ball.rect.clip(brick.rect)
        
        # Check which dimension has the smaller overlap
        if intersection.width < intersection.height:
            # Horizontal collision (left or right side)
            ball.bounce(horizontal=True)
        else:
            # Vertical collision (top or bottom side)
            ball.bounce(vertical=True)
        
        # Destroy the brick
        brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    This function modifies the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Bounce the ball vertically when hitting the paddle
    ball.bounce(vertical=True)
    
    # Optionally modify horizontal speed based on where ball hits paddle
    # Calculate relative hit position (-1.0 to 1.0)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
    
    # Adjust ball's horizontal speed based on hit position
    # This creates a more dynamic gameplay experience
    ball.speed_x = -relative_intersect_x * 5.0
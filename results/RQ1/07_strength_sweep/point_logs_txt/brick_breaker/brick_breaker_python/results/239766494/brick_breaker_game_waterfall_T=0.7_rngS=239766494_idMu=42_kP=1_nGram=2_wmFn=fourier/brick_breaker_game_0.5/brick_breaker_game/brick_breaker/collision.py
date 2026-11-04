"""Collision detection logic for the brick breaker game."""

from typing import Tuple
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if a ball collides with a brick.
    
    Args:
        ball (Ball): The ball to check collision for.
        brick (Brick): The brick to check collision with.
        
    Returns:
        bool: True if the ball and brick collide, False otherwise.
    """
    if not brick.exists:
        return False
        
    # Get ball and brick boundaries
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left, brick_top, brick_width, brick_height = brick.get_bounds()
    brick_right = brick_left + brick_width
    brick_bottom = brick_top + brick_height
    
    # Check for collision
    return (ball_left < brick_right and 
            ball_right > brick_left and 
            ball_top < brick_bottom and 
            ball_bottom > brick_top)
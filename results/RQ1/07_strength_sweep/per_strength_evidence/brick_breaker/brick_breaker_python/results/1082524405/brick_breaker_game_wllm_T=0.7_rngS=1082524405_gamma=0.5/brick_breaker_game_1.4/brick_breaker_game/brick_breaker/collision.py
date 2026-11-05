"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection logic used by the game
to determine when objects interact with each other.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        True if the ball and paddle collide, False otherwise
    """
    # Check if ball is below paddle (can't hit from above)
    if ball.y + ball.radius < paddle.y:
        return False
    
    # Check if ball is above paddle (can't hit from below)
    if ball.y - ball.radius > paddle.y + paddle.height:
        return False
    
    # Check if ball is to the left of paddle (can't hit from right)
    if ball.x + ball.radius < paddle.x:
        return False
    
    # Check if ball is to the right of paddle (can't hit from left)
    if ball.x - ball.radius > paddle.x + paddle.width:
        return False
    
    # If we reach here, there is a collision
    return True


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        True if the ball and brick collide, False otherwise
    """
    # Check if ball is above brick (can't hit from below)
    if ball.y - ball.radius > brick.y + brick.height:
        return False
    
    # Check if ball is below brick (can't hit from above)
    if ball.y + ball.radius < brick.y:
        return False
    
    # Check if ball is to the left of brick (can't hit from right)
    if ball.x - ball.radius > brick.x + brick.width:
        return False
    
    # Check if ball is to the right of brick (can't hit from left)
    if ball.x + ball.radius < brick.x:
        return False
    
    # If we reach here, there is a collision
    return True
"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities such as ball and bricks, ball and paddle, etc.
"""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    This function determines whether the ball intersects with the given brick
    based on their positions and dimensions.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with
        
    Returns:
        True if the ball and brick intersect, False otherwise
    """
    # Check if ball is to the left of the brick
    if ball.x + ball.radius < brick.x:
        return False
    
    # Check if ball is to the right of the brick
    if ball.x - ball.radius > brick.x + brick.width:
        return False
    
    # Check if ball is above the brick
    if ball.y + ball.radius < brick.y:
        return False
    
    # Check if ball is below the brick
    if ball.y - ball.radius > brick.y + brick.height:
        return False
    
    # If none of the above conditions are met, there's a collision
    return True


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    This function determines whether the ball intersects with the paddle
    based on their positions and dimensions.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        True if the ball and paddle intersect, False otherwise
    """
    # Check if ball is to the left of the paddle
    if ball.x + ball.radius < paddle.x:
        return False
    
    # Check if ball is to the right of the paddle
    if ball.x - ball.radius > paddle.x + paddle.width:
        return False
    
    # Check if ball is above the paddle
    if ball.y + ball.radius < paddle.y:
        return False
    
    # Check if ball is below the paddle
    if ball.y - ball.radius > paddle.y + paddle.height:
        return False
    
    # If none of the above conditions are met, there's a collision
    return True
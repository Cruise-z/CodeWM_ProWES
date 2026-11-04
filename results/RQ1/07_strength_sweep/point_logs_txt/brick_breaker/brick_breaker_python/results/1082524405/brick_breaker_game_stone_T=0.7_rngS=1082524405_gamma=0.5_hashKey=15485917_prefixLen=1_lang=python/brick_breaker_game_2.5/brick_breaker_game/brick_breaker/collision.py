"""
Collision detection rules for the brick breaker game.

This module contains pure functions for detecting collisions between
game entities, such as the ball and paddle, or the ball and bricks.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if a ball collides with another object.
    
    This function determines whether a ball has collided with another
    object (paddle or brick) based on their positions and dimensions.
    
    Args:
        ball: The ball object to check collision for.
        other: The other object (paddle or brick) to check collision against.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    if isinstance(other, Paddle):
        return _check_paddle_collision(ball, other)
    elif isinstance(other, Brick):
        return _check_brick_collision(ball, other)
    else:
        raise TypeError("Unsupported object type for collision detection")


def _check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check collision between ball and paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
        
    Returns:
        True if collision occurs, False otherwise.
    """
    # Check if ball's center is within paddle's vertical bounds
    if ball.y + ball.radius >= paddle.y and ball.y - ball.radius <= paddle.y + paddle.height:
        # Check if ball's center is within paddle's horizontal bounds
        if ball.x + ball.radius >= paddle.x and ball.x - ball.radius <= paddle.x + paddle.width:
            return True
    return False


def _check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        True if collision occurs, False otherwise.
    """
    # Check if ball's center is within brick's vertical bounds
    if ball.y + ball.radius >= brick.y and ball.y - ball.radius <= brick.y + brick.height:
        # Check if ball's center is within brick's horizontal bounds
        if ball.x + ball.radius >= brick.x and ball.x - ball.radius <= brick.x + brick.width:
            return True
    return False
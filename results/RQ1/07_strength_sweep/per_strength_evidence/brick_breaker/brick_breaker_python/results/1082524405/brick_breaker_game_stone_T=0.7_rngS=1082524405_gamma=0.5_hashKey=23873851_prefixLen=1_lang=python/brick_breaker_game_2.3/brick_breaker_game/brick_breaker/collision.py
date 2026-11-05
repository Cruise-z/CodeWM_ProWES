"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], 
                   obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Check if two game objects collide.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    # Handle Ball vs Paddle collision
    if isinstance(obj1, Ball) and isinstance(obj2, Paddle):
        return _ball_paddle_collision(obj1, obj2)
    
    # Handle Ball vs Brick collision
    if isinstance(obj1, Ball) and isinstance(obj2, Brick):
        return _ball_brick_collision(obj1, obj2)
    
    # Handle Paddle vs Ball collision (reverse order)
    if isinstance(obj1, Paddle) and isinstance(obj2, Ball):
        return _ball_paddle_collision(obj2, obj1)
    
    # Handle Brick vs Ball collision (reverse order)
    if isinstance(obj1, Brick) and isinstance(obj2, Ball):
        return _ball_brick_collision(obj2, obj1)
    
    # For other combinations, we don't consider them as collisions
    return False


def _ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Simple rectangle collision detection
    return (ball.x + ball.radius > paddle.x and
            ball.x - ball.radius < paddle.x + paddle.width and
            ball.y + ball.radius > paddle.y and
            ball.y - ball.radius < paddle.y + paddle.height)


def _ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    # Simple rectangle collision detection
    return (ball.x + ball.radius > brick.x and
            ball.x - ball.radius < brick.x + brick.width and
            ball.y + ball.radius > brick.y and
            ball.y - ball.radius < brick.y + brick.height)
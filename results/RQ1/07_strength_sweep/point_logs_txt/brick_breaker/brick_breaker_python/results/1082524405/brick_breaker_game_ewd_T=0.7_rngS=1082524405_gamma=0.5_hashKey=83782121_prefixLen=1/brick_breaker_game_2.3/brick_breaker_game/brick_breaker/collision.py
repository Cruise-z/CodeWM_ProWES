"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that can be tested independently
and used by the game engine to determine interactions between entities.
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
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Handle collision between ball and brick, updating ball direction and brick state.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if a collision occurred and was handled, False otherwise
    """
    if not brick.destroyed and check_collision(ball, brick):
        # Simple bounce logic - in a real game this could be more sophisticated
        # For now, we'll just destroy the brick and bounce the ball
        brick.destroy()
        return True
    return False


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Handle collision between ball and paddle, updating ball direction.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if a collision occurred and was handled, False otherwise
    """
    if check_collision(ball, paddle):
        # Simple vertical bounce off the paddle
        ball.bounce('vertical')
        return True
    return False


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls, updating ball direction.

    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Bottom wall - game over condition
    if ball.rect.bottom >= screen_height:
        # In a full implementation, this would trigger game over logic
        pass
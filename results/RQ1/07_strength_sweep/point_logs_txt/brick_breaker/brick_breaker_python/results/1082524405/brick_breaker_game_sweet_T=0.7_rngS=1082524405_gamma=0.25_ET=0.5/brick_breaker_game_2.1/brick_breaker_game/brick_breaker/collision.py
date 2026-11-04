"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Check if ball is within paddle's horizontal bounds
    if ball.x + ball.radius > paddle.x and ball.x - ball.radius < paddle.x + paddle.width:
        # Check if ball is within paddle's vertical bounds
        if ball.y + ball.radius > paddle.y and ball.y - ball.radius < paddle.y + paddle.height:
            return True
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Check if ball is within brick's horizontal bounds
    if ball.x + ball.radius > brick.x and ball.x - ball.radius < brick.x + brick.width:
        # Check if ball is within brick's vertical bounds
        if ball.y + ball.radius > brick.y and ball.y - ball.radius < brick.y + brick.height:
            return True
    return False


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision with screen walls.
    
    Args:
        ball: The ball object to handle collisions for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collision
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce("horizontal")
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce("vertical")
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce("vertical")


def handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision with the paddle.
    
    Args:
        ball: The ball object to handle collision for
        paddle: The paddle object to check collision against
    """
    if check_collision(ball, paddle):
        ball.bounce("vertical")


def handle_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision with a brick.
    
    Args:
        ball: The ball object to handle collision for
        brick: The brick object to check collision against
    """
    if check_brick_collision(ball, brick) and brick.alive:
        brick.destroy()
        ball.bounce("vertical")
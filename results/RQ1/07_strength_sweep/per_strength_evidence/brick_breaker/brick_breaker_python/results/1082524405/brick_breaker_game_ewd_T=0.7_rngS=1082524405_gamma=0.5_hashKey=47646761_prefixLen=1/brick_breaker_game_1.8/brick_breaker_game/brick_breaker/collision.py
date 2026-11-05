"""
Collision detection rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities such as ball and bricks, ball and paddle, etc.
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
        True if collision occurs, False otherwise
    """
    if not brick.exists:
        return False
        
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    return (
        ball_left < brick_right and
        ball_right > brick_left and
        ball_top < brick_bottom and
        ball_bottom > brick_top
    )


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with
        
    Returns:
        True if collision occurs, False otherwise
    """
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    return (
        ball_left < paddle_right and
        ball_right > paddle_left and
        ball_top < paddle_bottom and
        ball_bottom > paddle_top
    )


def check_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> Tuple[bool, bool, bool]:
    """
    Check if the ball collides with the screen walls.
    
    Args:
        ball: The ball object to check collision for
        screen_width: The width of the game screen
        screen_height: The height of the game screen
        
    Returns:
        A tuple of (left_collision, right_collision, top_collision, bottom_collision)
    """
    left_collision = ball.x - ball.radius <= 0
    right_collision = ball.x + ball.radius >= screen_width
    top_collision = ball.y - ball.radius <= 0
    bottom_collision = ball.y + ball.radius >= screen_height
    
    return (left_collision, right_collision, top_collision, bottom_collision)
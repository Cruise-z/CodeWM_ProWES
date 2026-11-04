"""
Collision detection rules for the brick breaker game.

This module implements the core collision detection logic used by the game
to determine when objects interact with each other.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.

    Args:
        ball: The ball object to check collision for.
        paddle: The paddle object to check collision with.

    Returns:
        True if the ball collides with the paddle, False otherwise.
    """
    # Get paddle bounds
    paddle_x, paddle_y, paddle_width, paddle_height = paddle.get_bounds()
    
    # Check if ball is within paddle's horizontal range
    if (ball.x + ball.radius >= paddle_x and 
        ball.x - ball.radius <= paddle_x + paddle_width):
        # Check if ball is within paddle's vertical range
        if (ball.y + ball.radius >= paddle_y and 
            ball.y - ball.radius <= paddle_y + paddle_height):
            return True
    
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for.
        brick: The brick object to check collision with.

    Returns:
        True if the ball collides with the brick, False otherwise.
    """
    # Skip collision check if brick is already destroyed
    if not brick.alive:
        return False
    
    # Get brick bounds
    brick_x, brick_y, brick_width, brick_height = brick.get_bounds()
    
    # Check if ball is within brick's horizontal range
    if (ball.x + ball.radius >= brick_x and 
        ball.x - ball.radius <= brick_x + brick_width):
        # Check if ball is within brick's vertical range
        if (ball.y + ball.radius >= brick_y and 
            ball.y - ball.radius <= brick_y + brick_height):
            return True
    
    return False


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.

    Args:
        ball: The ball object to check wall collision for.
        screen_width: The width of the game screen.
        screen_height: The height of the game screen.
    """
    # Left and right wall collision
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (game over condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce(vertical=True)
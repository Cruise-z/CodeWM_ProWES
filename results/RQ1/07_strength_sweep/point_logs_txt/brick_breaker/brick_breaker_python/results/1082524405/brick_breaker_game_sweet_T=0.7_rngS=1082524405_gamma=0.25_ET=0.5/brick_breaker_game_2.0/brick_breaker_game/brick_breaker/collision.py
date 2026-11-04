"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Tuple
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
    ball_bounds = (ball.x - ball.radius, ball.y - ball.radius,
                   ball.x + ball.radius, ball.y + ball.radius)
    paddle_bounds = paddle.get_bounds()
    
    return (ball_bounds[0] < paddle_bounds[2] and
            ball_bounds[2] > paddle_bounds[0] and
            ball_bounds[1] < paddle_bounds[3] and
            ball_bounds[3] > paddle_bounds[1])


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    if not brick.alive:
        return False
        
    ball_bounds = (ball.x - ball.radius, ball.y - ball.radius,
                   ball.x + ball.radius, ball.y + ball.radius)
    brick_bounds = brick.get_bounds()
    
    return (ball_bounds[0] < brick_bounds[2] and
            ball_bounds[2] > brick_bounds[0] and
            ball_bounds[1] < brick_bounds[3] and
            ball_bounds[3] > brick_bounds[1])


def handle_wall_collision(ball: Ball, screen_width: float, screen_height: float) -> None:
    """
    Handle collision with screen walls.
    
    Args:
        ball: The ball object to handle wall collision for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collision
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce(vertical=True)
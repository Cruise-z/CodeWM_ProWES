"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact with each other and how they should respond.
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


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response between a ball and a brick.
    
    When a ball hits a brick, the ball bounces and the brick is destroyed.
    
    Args:
        ball: The ball that collided with the brick
        brick: The brick that was hit by the ball
    """
    if not brick.is_destroyed:
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (reverse vertical direction)
        ball.bounce(vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between a ball and the paddle.
    
    When a ball hits the paddle, it bounces off in a direction based on where
    it hit the paddle.
    
    Args:
        ball: The ball that collided with the paddle
        paddle: The paddle that was hit by the ball
    """
    # Calculate where the ball hit the paddle
    paddle_center = paddle.x + paddle.width / 2
    ball_center = ball.x
    
    # Determine bounce angle based on where the ball hit the paddle
    offset = (ball_center - paddle_center) / (paddle.width / 2)
    
    # Bounce the ball vertically
    ball.bounce(vertical=True)
    
    # Add some horizontal speed based on where the ball hit the paddle
    ball.speed_x = offset * 5.0


def handle_wall_collision(ball: Ball) -> None:
    """
    Handle collision response when the ball hits a wall.
    
    Args:
        ball: The ball that hit a wall
    """
    # Bounce off left and right walls
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= 800:
        ball.bounce(horizontal=True)
    
    # Bounce off top wall
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
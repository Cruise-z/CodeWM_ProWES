"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.brick import Brick
from brick_breaker.paddle import Paddle


def detect_collision(ball: Ball, other: object) -> bool:
    """Detect collision between ball and another object.
    
    Args:
        ball: The ball object
        other: Another game object (Brick or Paddle)
        
    Returns:
        True if collision detected, False otherwise
    """
    ball_left, ball_top, ball_right, ball_bottom = ball.get_bounds()
    other_left, other_top, other_right, other_bottom = other.get_bounds()
    
    # Check if rectangles overlap
    return (ball_left < other_right and 
            ball_right > other_left and 
            ball_top < other_bottom and 
            ball_bottom > other_top)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Reverse vertical direction when hitting paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Reverse both directions (default bounce)
    ball.bounce(horizontal=True, vertical=True)
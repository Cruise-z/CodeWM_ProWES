"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def detect_collision(ball: Ball, paddle: Paddle) -> bool:
    """Detect if the ball collides with the paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    paddle_bounds = paddle.get_bounds()
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle_bounds
    
    # Check if the ball's bounding box intersects with the paddle's bounding box
    return (ball_left < paddle_right and 
            ball_right > paddle_left and 
            ball_top < paddle_bottom and 
            ball_bottom > paddle_top)


def detect_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Detect if the ball collides with a brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    if brick.is_destroyed:
        return False
        
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_bounds = brick.get_bounds()
    brick_left, brick_top, brick_right, brick_bottom = brick_bounds
    
    # Check if the ball's bounding box intersects with the brick's bounding box
    return (ball_left < brick_right and 
            ball_right > brick_left and 
            ball_top < brick_bottom and 
            ball_bottom > brick_top)


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Resolve the collision between the ball and the paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Simple vertical bounce when hitting the paddle
    ball.bounce(vertical=True)


def resolve_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Resolve the collision between the ball and a brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Destroy the brick when hit
    brick.destroy()
    
    # Bounce the ball - simple implementation
    # In a real game, this could depend on where the ball hits the brick
    ball.bounce(vertical=True)
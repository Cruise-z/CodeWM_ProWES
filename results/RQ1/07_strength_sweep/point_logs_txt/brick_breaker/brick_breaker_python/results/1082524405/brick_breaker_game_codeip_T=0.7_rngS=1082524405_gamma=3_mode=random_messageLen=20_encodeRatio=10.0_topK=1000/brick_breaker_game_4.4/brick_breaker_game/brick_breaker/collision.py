"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """Check if the ball collides with another object.
    
    Args:
        ball (Ball): The ball object to check collision for.
        other (object): The other object to check collision against.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    if isinstance(other, Paddle):
        return ball.rect.colliderect(other.rect)
    elif isinstance(other, Brick):
        return ball.rect.colliderect(other.rect) and not other.destroyed
    return False


def handle_ball_collision(ball: Ball, other: object) -> None:
    """Handle collision response for the ball.
    
    Args:
        ball (Ball): The ball object involved in collision.
        other (object): The other object collided with.
    """
    if isinstance(other, Paddle):
        # Simple vertical bounce off paddle
        ball.bounce(vertical=True)
    elif isinstance(other, Brick):
        if not other.destroyed:
            # Bounce off brick and destroy it
            ball.bounce(vertical=True)
            other.destroy()
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(entity_a: Union[Ball, Brick, Paddle], entity_b: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two entities collide with each other.

    Args:
        entity_a: First entity to check for collision
        entity_b: Second entity to check for collision

    Returns:
        True if the entities collide, False otherwise
    """
    return entity_a.rect.colliderect(entity_b.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    When the ball hits a brick, the brick is destroyed and the ball bounces
    in the appropriate direction based on which side was hit.

    Args:
        ball: The ball that collided with the brick
        brick: The brick that was hit
    """
    if not brick.alive:
        return
        
    # Destroy the brick
    brick.destroy()
    
    # Determine bounce direction based on overlap
    # Calculate overlap in x and y directions
    dx = ball.rect.centerx - brick.rect.centerx
    dy = ball.rect.centery - brick.rect.centery
    
    # Determine which axis to bounce based on the larger overlap
    if abs(dx) > abs(dy):
        ball.bounce('x')
    else:
        ball.bounce('y')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    When the ball hits the paddle, it bounces upward with a vertical component
    and potentially horizontal movement based on where it hit the paddle.

    Args:
        ball: The ball that collided with the paddle
        paddle: The paddle that was hit
    """
    # Bounce the ball upward
    ball.bounce('y')
    
    # Add some horizontal movement based on where the ball hit the paddle
    # Calculate relative position on paddle (from -1 to 1)
    relative_intercept = (ball.rect.centerx - paddle.rect.centerx) / (paddle.width / 2)
    
    # Adjust ball's horizontal velocity based on where it hit the paddle
    # This creates a more realistic bounce angle
    ball.velocity_x = relative_intercept * 5.0
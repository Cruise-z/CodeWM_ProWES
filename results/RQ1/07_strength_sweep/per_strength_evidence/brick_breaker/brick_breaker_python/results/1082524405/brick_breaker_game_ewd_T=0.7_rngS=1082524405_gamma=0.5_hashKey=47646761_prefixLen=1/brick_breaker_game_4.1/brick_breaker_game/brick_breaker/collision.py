"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses based on the collision type.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from typing import Tuple, Union


def detect_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Detect if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_wall_collision(ball: Ball, screen_width: float, screen_height: float) -> None:
    """
    Handle collisions between the ball and game window boundaries.
    
    Args:
        ball: The ball object that might collide with walls
        screen_width: Width of the game window
        screen_height: Height of the game window
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce('vertical')


def handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between the ball and the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    if detect_collision(ball, paddle):
        # Determine which side of the paddle was hit
        # For simplicity, we'll treat it as a vertical bounce
        ball.bounce('vertical')


def handle_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between the ball and a brick.
    
    Args:
        ball: The ball object
        brick: The brick object that was hit
    """
    if detect_collision(ball, brick) and not brick.destroyed:
        # Simple collision response - reverse vertical direction
        # In a more complex implementation, this could depend on where 
        # the ball hit the brick (corner vs center)
        ball.bounce('vertical')
        brick.destroy()
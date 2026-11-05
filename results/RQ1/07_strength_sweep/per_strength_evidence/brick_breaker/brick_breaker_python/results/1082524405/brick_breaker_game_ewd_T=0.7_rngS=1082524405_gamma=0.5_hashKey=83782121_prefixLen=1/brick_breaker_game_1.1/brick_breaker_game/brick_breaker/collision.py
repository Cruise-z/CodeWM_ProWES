"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they should respond to those interactions.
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
    Handle the collision response between ball and brick.
    
    When a ball hits a brick, the brick is destroyed and the ball bounces.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    if not brick.destroyed:
        brick.destroy()
        # Simple bounce - reverse vertical direction
        ball.bounce('y')


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response between ball and paddle.
    
    When a ball hits the paddle, it bounces off with potential angle change
    based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Bounce the ball vertically
    ball.bounce('y')
    
    # Add some horizontal movement based on where the ball hits the paddle
    # Calculate relative hit position (-1.0 to 1.0)
    relative_intercept_x = (ball.x - paddle.get_center_x()) / (paddle.width / 2)
    
    # Adjust ball speed based on hit position
    ball.speed_x = relative_intercept_x * abs(ball.speed_x)


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('x')
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('y')
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        # In a real game, this would trigger a game over state
        # For now, we just bounce to keep the simulation going
        ball.bounce('y')
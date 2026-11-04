"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """Check if two game objects collide.

    Args:
        obj1: First game object (Ball, Brick, or Paddle).
        obj2: Second game object (Ball, Brick, or Paddle).

    Returns:
        bool: True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    if not brick.destroyed:
        # Simple bounce logic - reverse both directions
        ball.bounce(horizontal=True, vertical=True)
        brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Bounce the ball off the paddle
    ball.bounce(vertical=True)


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Handle collisions with screen walls.

    Args:
        ball: The ball object.
        screen_width: Width of the screen.
        screen_height: Height of the screen.
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce(vertical=True)
"""Collision detection and response logic for the brick breaker game."""

from typing import Tuple, Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for.
        other: The brick or paddle to check collision against.

    Returns:
        True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(other.rect)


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
    # Reverse vertical direction only
    ball.bounce(vertical=True)


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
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
    
    # Bottom wall collision (game over condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce(vertical=True)
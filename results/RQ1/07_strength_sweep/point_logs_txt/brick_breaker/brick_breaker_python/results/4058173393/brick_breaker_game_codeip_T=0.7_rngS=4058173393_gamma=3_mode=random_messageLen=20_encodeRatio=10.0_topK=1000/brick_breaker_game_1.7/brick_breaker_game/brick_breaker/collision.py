"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if there is a collision, False otherwise.
    """
    if not brick.destroyed:
        return ball.rect.colliderect(brick.rect)
    return False


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    if not brick.destroyed:
        # Simple collision response - bounce in both directions
        ball.bounce(horizontal=True, vertical=True)
        brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle) -> None:
    """Handle the collision response between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Bounce the ball upwards when hitting the paddle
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
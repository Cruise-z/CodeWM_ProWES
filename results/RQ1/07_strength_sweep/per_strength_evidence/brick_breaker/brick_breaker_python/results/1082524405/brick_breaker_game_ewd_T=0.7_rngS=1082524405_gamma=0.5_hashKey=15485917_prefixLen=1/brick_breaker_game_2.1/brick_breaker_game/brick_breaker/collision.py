"""Collision detection and response rules for the brick breaker game."""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if collision occurs, False otherwise.
    """
    if not brick.is_alive:
        return False

    # Check if ball is within brick's horizontal bounds
    if ball.x + ball.radius < brick.x or ball.x - ball.radius > brick.x + brick.width:
        return False

    # Check if ball is within brick's vertical bounds
    if ball.y + ball.radius < brick.y or ball.y - ball.radius > brick.y + brick.height:
        return False

    return True


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision response between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    if not brick.is_alive:
        return

    # Simple collision response - bounce in opposite direction
    ball.bounce(horizontal=True, vertical=True)
    brick.destroy()


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.

    Returns:
        True if collision occurs, False otherwise.
    """
    # Check if ball is within paddle's horizontal bounds
    if ball.x + ball.radius < paddle.x or ball.x - ball.radius > paddle.x + paddle.width:
        return False

    # Check if ball is within paddle's vertical bounds
    if ball.y + ball.radius < paddle.y or ball.y - ball.radius > paddle.y + paddle.height:
        return False

    return True


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Bounce the ball upward when hitting the paddle
    ball.bounce(vertical=True)
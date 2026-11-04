"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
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
    # Check if ball is within brick's horizontal bounds
    if ball.x + ball.radius >= brick.x and ball.x - ball.radius <= brick.x + brick.width:
        # Check if ball is within brick's vertical bounds
        if ball.y + ball.radius >= brick.y and ball.y - ball.radius <= brick.y + brick.height:
            return True
    return False


def check_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.

    Returns:
        True if collision occurs, False otherwise.
    """
    # Check if ball is within paddle's horizontal bounds
    if ball.x + ball.radius >= paddle.x and ball.x - ball.radius <= paddle.x + paddle.width:
        # Check if ball is within paddle's vertical bounds
        if ball.y + ball.radius >= paddle.y and ball.y - ball.radius <= paddle.y + paddle.height:
            return True
    return False


def handle_wall_collision(ball: Ball, screen_width: float, screen_height: float) -> None:
    """Handle collisions with screen walls.

    Args:
        ball: The ball object.
        screen_width: The width of the game screen.
        screen_height: The height of the game screen.
    """
    # Left and right wall collision
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (game over condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce(vertical=True)


def handle_bricks_collision(ball: Ball, bricks: list[Brick]) -> bool:
    """Handle collisions with bricks.

    Args:
        ball: The ball object.
        bricks: List of brick objects.

    Returns:
        True if any brick was hit, False otherwise.
    """
    for brick in bricks:
        if brick.is_alive and check_collision(ball, brick):
            brick.destroy()
            ball.bounce(vertical=True)
            return True
    return False


def handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collisions with the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_paddle_collision(ball, paddle):
        ball.bounce(vertical=True)
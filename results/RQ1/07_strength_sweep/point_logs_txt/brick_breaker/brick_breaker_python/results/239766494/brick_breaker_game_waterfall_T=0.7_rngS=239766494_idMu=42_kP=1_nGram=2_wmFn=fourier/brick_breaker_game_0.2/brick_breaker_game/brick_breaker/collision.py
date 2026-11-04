"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """Check if the ball collides with a brick or paddle.

    Args:
        ball: The ball object
        other: The brick or paddle object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius

    # Get other object bounds
    other_left, other_top, other_right, other_bottom = other.get_bounds()

    # Check for collision
    return (
        ball_left < other_right and
        ball_right > other_left and
        ball_top < other_bottom and
        ball_bottom > other_top
    )


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Simple bounce logic - reverse both directions
    ball.bounce(horizontal=True, vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Get ball and paddle positions
    ball_center_x = ball.x
    paddle_center_x = paddle.x + paddle.width / 2
    
    # Calculate bounce angle based on where ball hits paddle
    # This creates a more dynamic gameplay experience
    relative_intercept = (ball_center_x - paddle_center_x) / (paddle.width / 2)
    
    # Adjust bounce angle
    ball.set_velocity(
        relative_intercept * 5.0,  # Horizontal velocity based on hit position
        -abs(ball.get_velocity()[1])  # Always bounce upward
    )
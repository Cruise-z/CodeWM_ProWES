"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object to check collision for.
        brick: The brick object to check collision with.

    Returns:
        True if there is a collision, False otherwise.
    """
    if brick.destroyed:
        return False
    
    return ball.rect.colliderect(brick.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    This function updates the ball's direction and marks the brick as destroyed.

    Args:
        ball: The ball involved in the collision.
        brick: The brick involved in the collision.
    """
    # Mark the brick as destroyed
    brick.destroy()
    
    # Reverse ball's vertical direction
    ball.bounce(vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle) -> None:
    """Handle the collision response between ball and paddle.

    Args:
        ball: The ball involved in the collision.
        paddle: The paddle involved in the collision.
    """
    # Reverse ball's vertical direction
    ball.bounce(vertical=True)
    
    # Optional: Add some horizontal movement based on where the ball hits the paddle
    # Calculate the relative position of the ball on the paddle (between -1 and 1)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
    
    # Adjust the bounce angle based on where the ball hits the paddle
    ball.speed[0] = -relative_intersect_x * 5  # Adjust the multiplier to change the angle sensitivity
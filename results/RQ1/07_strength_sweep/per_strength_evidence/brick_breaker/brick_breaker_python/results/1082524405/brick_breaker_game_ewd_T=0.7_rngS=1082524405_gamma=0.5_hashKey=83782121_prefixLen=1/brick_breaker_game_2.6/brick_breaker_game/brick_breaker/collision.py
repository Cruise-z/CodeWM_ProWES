"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when objects
interact and how they should respond to each other.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: Union[Brick, Paddle]) -> bool:
    """
    Check if a ball collides with a brick or paddle.

    Args:
        ball: The ball object to check collision for
        other: The brick or paddle object to check collision against

    Returns:
        True if collision occurs, False otherwise
    """
    # Calculate the closest point on the rectangle to the circle
    closest_x = max(other.x, min(ball.x, other.x + other.width))
    closest_y = max(other.y, min(ball.y, other.y + other.height))

    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y

    # If the distance is less than the circle's radius, an intersection occurs
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def resolve_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Resolve collision between ball and brick.

    This function handles the response when a ball hits a brick,
    including changing the ball's direction and destroying the brick.

    Args:
        ball: The ball involved in the collision
        brick: The brick involved in the collision
    """
    # Destroy the brick
    brick.destroy()

    # Simple bounce logic - reverse both directions
    ball.bounce('horizontal')
    ball.bounce('vertical')


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Resolve collision between ball and paddle.

    This function handles the response when a ball hits the paddle,
    including changing the ball's vertical direction.

    Args:
        ball: The ball involved in the collision
        paddle: The paddle involved in the collision
    """
    # Reverse only the vertical direction
    ball.bounce('vertical')
"""Collision detection and response logic for the brick breaker game."""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.

    Returns:
        True if there is a collision, False otherwise.
    """
    # Get ball position and radius
    ball_x, ball_y = ball.get_position()
    ball_radius = ball.get_radius()

    # Get paddle position and dimensions
    paddle_x, paddle_y = paddle.get_position()
    paddle_width, paddle_height = paddle.get_dimensions()

    # Calculate the closest point on the paddle to the ball
    closest_x = max(paddle_x, min(ball_x, paddle_x + paddle_width))
    closest_y = max(paddle_y, min(ball_y, paddle_y + paddle_height))

    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y

    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) < (ball_radius ** 2)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        True if there is a collision, False otherwise.
    """
    # Skip collision check if brick is already destroyed
    if brick.is_destroyed:
        return False

    # Get ball position and radius
    ball_x, ball_y = ball.get_position()
    ball_radius = ball.get_radius()

    # Get brick position and dimensions
    brick_x, brick_y = brick.get_position()
    brick_width, brick_height = brick.get_dimensions()

    # Calculate the closest point on the brick to the ball
    closest_x = max(brick_x, min(ball_x, brick_x + brick_width))
    closest_y = max(brick_y, min(ball_y, brick_y + brick_height))

    # Calculate the distance between the ball's center and this closest point
    distance_x = ball_x - closest_x
    distance_y = ball_y - closest_y

    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) < (ball_radius ** 2)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.
    """
    # Mark the brick as destroyed
    brick.destroy()

    # Simple bounce logic - reverse both directions for a basic collision response
    ball.bounce(horizontal=True, vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle the collision response between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    # Get ball position and radius
    ball_x, ball_y = ball.get_position()
    ball_radius = ball.get_radius()

    # Get paddle position and dimensions
    paddle_x, paddle_y = paddle.get_position()
    paddle_width, paddle_height = paddle.get_dimensions()

    # Calculate the closest point on the paddle to the ball
    closest_x = max(paddle_x, min(ball_x, paddle_x + paddle_width))
    closest_y = max(paddle_y, min(ball_y, paddle_y + paddle_height))

    # Determine which side of the paddle was hit
    # Calculate distances to each edge
    dist_left = abs(ball_x - paddle_x)
    dist_right = abs(ball_x - (paddle_x + paddle_width))
    dist_top = abs(ball_y - paddle_y)
    dist_bottom = abs(ball_y - (paddle_y + paddle_height))

    # Find the minimum distance to determine which edge was hit
    min_dist = min(dist_left, dist_right, dist_top, dist_bottom)

    # Handle collision based on which edge was hit
    if min_dist == dist_top:
        # Hit the top of the paddle
        ball.bounce(vertical=True)
    elif min_dist == dist_bottom:
        # Hit the bottom of the paddle
        ball.bounce(vertical=True)
    elif min_dist == dist_left:
        # Hit the left side of the paddle
        ball.bounce(horizontal=True)
    elif min_dist == dist_right:
        # Hit the right side of the paddle
        ball.bounce(horizontal=True)
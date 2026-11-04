"""Collision detection and response logic for the brick breaker game."""

from typing import Tuple


def check_collision(
    ball_left: float,
    ball_top: float,
    ball_right: float,
    ball_bottom: float,
    object_left: float,
    object_top: float,
    object_right: float,
    object_bottom: float
) -> bool:
    """Check if a ball collides with a rectangular object.

    Args:
        ball_left: Left edge of the ball's bounding box
        ball_top: Top edge of the ball's bounding box
        ball_right: Right edge of the ball's bounding box
        ball_bottom: Bottom edge of the ball's bounding box
        object_left: Left edge of the object's bounding box
        object_top: Top edge of the object's bounding box
        object_right: Right edge of the object's bounding box
        object_bottom: Bottom edge of the object's bounding box

    Returns:
        True if there is a collision, False otherwise
    """
    return (
        ball_left < object_right and
        ball_right > object_left and
        ball_top < object_bottom and
        ball_bottom > object_top
    )


def check_paddle_collision(
    ball_left: float,
    ball_top: float,
    ball_right: float,
    ball_bottom: float,
    paddle_left: float,
    paddle_top: float,
    paddle_right: float,
    paddle_bottom: float
) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball_left: Left edge of the ball's bounding box
        ball_top: Top edge of the ball's bounding box
        ball_right: Right edge of the ball's bounding box
        ball_bottom: Bottom edge of the ball's bounding box
        paddle_left: Left edge of the paddle's bounding box
        paddle_top: Top edge of the paddle's bounding box
        paddle_right: Right edge of the paddle's bounding box
        paddle_bottom: Bottom edge of the paddle's bounding box

    Returns:
        True if there is a collision with the paddle, False otherwise
    """
    return check_collision(
        ball_left, ball_top, ball_right, ball_bottom,
        paddle_left, paddle_top, paddle_right, paddle_bottom
    )


def check_brick_collision(
    ball_left: float,
    ball_top: float,
    ball_right: float,
    ball_bottom: float,
    brick_left: float,
    brick_top: float,
    brick_right: float,
    brick_bottom: float
) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball_left: Left edge of the ball's bounding box
        ball_top: Top edge of the ball's bounding box
        ball_right: Right edge of the ball's bounding box
        ball_bottom: Bottom edge of the ball's bounding box
        brick_left: Left edge of the brick's bounding box
        brick_top: Top edge of the brick's bounding box
        brick_right: Right edge of the brick's bounding box
        brick_bottom: Bottom edge of the brick's bounding box

    Returns:
        True if there is a collision with the brick, False otherwise
    """
    return check_collision(
        ball_left, ball_top, ball_right, ball_bottom,
        brick_left, brick_top, brick_right, brick_bottom
    )


def resolve_ball_paddle_collision(
    ball_left: float,
    ball_top: float,
    ball_right: float,
    ball_bottom: float,
    paddle_left: float,
    paddle_top: float,
    paddle_right: float,
    paddle_bottom: float,
    ball_dx: float,
    ball_dy: float
) -> Tuple[float, float]:
    """Resolve collision between ball and paddle by adjusting ball velocity.

    Args:
        ball_left: Left edge of the ball's bounding box
        ball_top: Top edge of the ball's bounding box
        ball_right: Right edge of the ball's bounding box
        ball_bottom: Bottom edge of the ball's bounding box
        paddle_left: Left edge of the paddle's bounding box
        paddle_top: Top edge of the paddle's bounding box
        paddle_right: Right edge of the paddle's bounding box
        paddle_bottom: Bottom edge of the paddle's bounding box
        ball_dx: Current horizontal velocity of the ball
        ball_dy: Current vertical velocity of the ball

    Returns:
        A tuple containing (new_dx, new_dy) velocities after collision
    """
    # Calculate overlap in each axis
    left_overlap = ball_right - paddle_left
    right_overlap = paddle_right - ball_left
    top_overlap = ball_bottom - paddle_top
    bottom_overlap = paddle_bottom - ball_top

    # Find minimum overlap to determine collision direction
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)

    # Resolve collision based on which side had minimum overlap
    if min_overlap == left_overlap or min_overlap == right_overlap:
        # Horizontal collision - reverse x velocity
        new_dx = -ball_dx
        new_dy = ball_dy
    else:
        # Vertical collision - reverse y velocity
        new_dx = ball_dx
        new_dy = -ball_dy

    return (new_dx, new_dy)


def resolve_ball_brick_collision(
    ball_left: float,
    ball_top: float,
    ball_right: float,
    ball_bottom: float,
    brick_left: float,
    brick_top: float,
    brick_right: float,
    brick_bottom: float,
    ball_dx: float,
    ball_dy: float
) -> Tuple[float, float]:
    """Resolve collision between ball and brick by adjusting ball velocity.

    Args:
        ball_left: Left edge of the ball's bounding box
        ball_top: Top edge of the ball's bounding box
        ball_right: Right edge of the ball's bounding box
        ball_bottom: Bottom edge of the ball's bounding box
        brick_left: Left edge of the brick's bounding box
        brick_top: Top edge of the brick's bounding box
        brick_right: Right edge of the brick's bounding box
        brick_bottom: Bottom edge of the brick's bounding box
        ball_dx: Current horizontal velocity of the ball
        ball_dy: Current vertical velocity of the ball

    Returns:
        A tuple containing (new_dx, new_dy) velocities after collision
    """
    # Calculate overlap in each axis
    left_overlap = ball_right - brick_left
    right_overlap = brick_right - ball_left
    top_overlap = ball_bottom - brick_top
    bottom_overlap = brick_bottom - ball_top

    # Find minimum overlap to determine collision direction
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)

    # Resolve collision based on which side had minimum overlap
    if min_overlap == left_overlap or min_overlap == right_overlap:
        # Horizontal collision - reverse x velocity
        new_dx = -ball_dx
        new_dy = ball_dy
    else:
        # Vertical collision - reverse y velocity
        new_dx = ball_dx
        new_dy = -ball_dy

    return (new_dx, new_dy)
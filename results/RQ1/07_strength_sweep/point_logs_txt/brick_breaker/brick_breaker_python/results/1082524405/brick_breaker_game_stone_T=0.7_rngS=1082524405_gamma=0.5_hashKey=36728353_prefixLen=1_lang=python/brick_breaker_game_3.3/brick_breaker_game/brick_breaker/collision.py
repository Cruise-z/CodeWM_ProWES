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
    """Check if a ball collides with a game object using bounding box intersection.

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
        bool: True if there is a collision, False otherwise
    """
    return (
        ball_left < object_right and
        ball_right > object_left and
        ball_top < object_bottom and
        ball_bottom > object_top
    )


def check_ball_paddle_collision(ball_bbox: Tuple[float, float, float, float], 
                               paddle_bbox: Tuple[float, float, float, float]) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball_bbox: Tuple of (ball_left, ball_top, ball_right, ball_bottom)
        paddle_bbox: Tuple of (paddle_left, paddle_top, paddle_right, paddle_bottom)

    Returns:
        bool: True if there is a collision, False otherwise
    """
    ball_left, ball_top, ball_right, ball_bottom = ball_bbox
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle_bbox
    
    return check_collision(
        ball_left, ball_top, ball_right, ball_bottom,
        paddle_left, paddle_top, paddle_right, paddle_bottom
    )


def check_ball_brick_collision(ball_bbox: Tuple[float, float, float, float], 
                              brick_bbox: Tuple[float, float, float, float]) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball_bbox: Tuple of (ball_left, ball_top, ball_right, ball_bottom)
        brick_bbox: Tuple of (brick_left, brick_top, brick_right, brick_bottom)

    Returns:
        bool: True if there is a collision, False otherwise
    """
    ball_left, ball_top, ball_right, ball_bottom = ball_bbox
    brick_left, brick_top, brick_right, brick_bottom = brick_bbox
    
    return check_collision(
        ball_left, ball_top, ball_right, ball_bottom,
        brick_left, brick_top, brick_right, brick_bottom
    )


def resolve_collision(ball, paddle, bricks):
    """Resolve collisions between the ball and game objects.

    Args:
        ball: The Ball instance
        paddle: The Paddle instance
        bricks: List of Brick instances
    """
    # Get ball bounding box
    ball_left, ball_top, ball_right, ball_bottom = ball.get_bounding_box()
    
    # Check collision with paddle
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounding_box()
    if check_collision(
        ball_left, ball_top, ball_right, ball_bottom,
        paddle_left, paddle_top, paddle_right, paddle_bottom
    ):
        # Simple vertical bounce off paddle
        ball.bounce('vertical')
        
    # Check collision with bricks
    for brick in bricks:
        if not brick.is_destroyed():
            brick_left, brick_top, brick_right, brick_bottom = brick.get_bounding_box()
            if check_collision(
                ball_left, ball_top, ball_right, ball_bottom,
                brick_left, brick_top, brick_right, brick_bottom
            ):
                brick.destroy()
                ball.bounce('vertical')
                break  # Only handle one collision per frame
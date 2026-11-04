"""Collision detection and response logic for the Brick Breaker game."""

from typing import Tuple


def check_collision(rect1: Tuple[int, int, int, int], rect2: Tuple[int, int, int, int]) -> bool:
    """Check if two rectangles collide.

    Args:
        rect1: First rectangle as (x, y, width, height).
        rect2: Second rectangle as (x, y, width, height).

    Returns:
        True if the rectangles overlap, False otherwise.
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2

    # Check if rectangles overlap
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def calculate_collision_normal(ball_position: Tuple[float, float],
                              ball_radius: int,
                              brick_position: Tuple[int, int],
                              brick_width: int,
                              brick_height: int) -> Tuple[float, float]:
    """Calculate the normal vector for collision response between ball and brick.

    Args:
        ball_position: Current position of the ball (x, y).
        ball_radius: Radius of the ball.
        brick_position: Position of the brick (x, y).
        brick_width: Width of the brick.
        brick_height: Height of the brick.

    Returns:
        Normal vector (nx, ny) for the collision response.
    """
    bx, by = brick_position
    bw, bh = brick_width, brick_height
    px, py = ball_position

    # Find closest point on brick to ball center
    closest_x = max(bx, min(px, bx + bw))
    closest_y = max(by, min(py, by + bh))

    # Calculate distance from ball center to closest point
    distance_x = px - closest_x
    distance_y = py - closest_y

    # Calculate normal vector
    normal_x = distance_x
    normal_y = distance_y

    # Handle case where ball is at corner of brick
    if distance_x == 0 and distance_y == 0:
        # Ball is centered on brick - use arbitrary normal
        normal_x = 1
        normal_y = 0
    else:
        # Normalize the vector
        length = (distance_x**2 + distance_y**2)**0.5
        if length > 0:
            normal_x /= length
            normal_y /= length

    return (normal_x, normal_y)
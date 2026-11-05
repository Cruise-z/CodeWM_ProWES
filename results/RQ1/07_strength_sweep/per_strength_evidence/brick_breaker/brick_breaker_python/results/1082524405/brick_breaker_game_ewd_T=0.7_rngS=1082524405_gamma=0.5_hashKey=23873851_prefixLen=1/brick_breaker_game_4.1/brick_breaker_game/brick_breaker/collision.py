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
    brx, bry = ball_position
    
    # Calculate the center of the brick
    brick_center_x = bx + brick_width / 2
    brick_center_y = by + brick_height / 2
    
    # Calculate the center of the ball
    ball_center_x = brx
    ball_center_y = bry
    
    # Calculate the distance from ball center to brick center
    dx = ball_center_x - brick_center_x
    dy = ball_center_y - brick_center_y
    
    # Calculate the closest point on the brick to the ball
    closest_x = max(bx, min(ball_center_x, bx + brick_width))
    closest_y = max(by, min(ball_center_y, by + brick_height))
    
    # Calculate the distance from ball center to closest point
    distance_x = ball_center_x - closest_x
    distance_y = ball_center_y - closest_y
    
    # Check if the ball is colliding with the brick
    if abs(distance_x) < ball_radius and abs(distance_y) < ball_radius:
        # Calculate the normal vector
        # The normal vector points from the closest point on the brick to the ball center
        normal_x = -distance_x
        normal_y = -distance_y
        
        # Normalize the normal vector
        length = (normal_x ** 2 + normal_y ** 2) ** 0.5
        if length > 0:
            normal_x /= length
            normal_y /= length
            
        return (normal_x, normal_y)
    
    # If not colliding, return zero vector
    return (0.0, 0.0)
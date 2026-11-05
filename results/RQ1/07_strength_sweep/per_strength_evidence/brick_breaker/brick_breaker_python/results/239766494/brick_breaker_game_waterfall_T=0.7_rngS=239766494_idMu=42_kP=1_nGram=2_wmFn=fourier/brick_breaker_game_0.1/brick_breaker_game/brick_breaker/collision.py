"""Collision detection and response logic for the brick breaker game."""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """Check if the ball collides with another object.

    Args:
        ball: The ball object to check collision for.
        other: The other object (brick or paddle) to check collision with.

    Returns:
        True if there is a collision, False otherwise.
    """
    # Get ball bounding box
    ball_left, ball_top, ball_right, ball_bottom = ball.get_bounding_box()
    
    # Get other object bounds
    other_left, other_top, other_right, other_bottom = other.get_bounds()
    
    # Check for collision
    return (ball_left < other_right and
            ball_right > other_left and
            ball_top < other_bottom and
            ball_bottom > other_top)


def handle_ball_collision(ball: Ball, paddle: Paddle, bricks: list) -> Tuple[bool, int]:
    """Handle collisions for the ball with paddle and bricks.

    Args:
        ball: The ball object.
        paddle: The paddle object.
        bricks: List of brick objects.

    Returns:
        A tuple containing (is_collision, score_change) where:
        - is_collision: True if any collision occurred.
        - score_change: Points earned from destroyed bricks.
    """
    score_change = 0
    is_collision = False
    
    # Check collision with paddle
    if check_collision(ball, paddle):
        # Bounce the ball off the paddle
        ball.bounce(vertical=True)
        is_collision = True
        
    # Check collision with bricks
    for brick in bricks:
        if not brick.is_destroyed() and check_collision(ball, brick):
            # Destroy the brick
            if brick.destroy():
                score_change += brick.get_points()
            
            # Bounce the ball off the brick
            ball.bounce(vertical=True)
            is_collision = True
            
    return (is_collision, score_change)
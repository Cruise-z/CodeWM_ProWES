"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple
from .ball import Ball
from .brick import Brick


def check_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.
    
    Args:
        ball (Ball): The ball object to check collision for.
        brick (Brick): The brick object to check collision with.
        
    Returns:
        bool: True if the ball and brick collide, False otherwise.
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get brick bounds
    brick_left, brick_top, brick_width, brick_height = brick.get_bounds()
    brick_right = brick_left + brick_width
    brick_bottom = brick_top + brick_height
    
    # Check for collision
    return (ball_left < brick_right and
            ball_right > brick_left and
            ball_top < brick_bottom and
            ball_bottom > brick_top)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle the collision response between ball and brick.
    
    This function modifies the ball's velocity based on where it hits the brick.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        brick (Brick): The brick object involved in the collision.
    """
    # Get ball and brick bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    brick_left, brick_top, brick_width, brick_height = brick.get_bounds()
    brick_right = brick_left + brick_width
    brick_bottom = brick_top + brick_height
    
    # Calculate overlap in each direction
    left_overlap = ball_right - brick_left
    right_overlap = brick_right - ball_left
    top_overlap = ball_bottom - brick_top
    bottom_overlap = brick_bottom - ball_top
    
    # Find the smallest overlap to determine collision side
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    if min_overlap == left_overlap or min_overlap == right_overlap:
        # Horizontal collision - reverse horizontal velocity
        ball.bounce(horizontal=True)
    else:
        # Vertical collision - reverse vertical velocity
        ball.bounce(vertical=True)
    
    # Mark brick as destroyed
    brick.destroy()
"""Collision detection and response rules for the Brick Breaker game."""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if collision occurs, False otherwise
    """
    # Check if ball is within paddle's x bounds
    if ball.x + ball.radius > paddle.x and ball.x - ball.radius < paddle.x + paddle.width:
        # Check if ball is within paddle's y bounds
        if ball.y + ball.radius > paddle.y and ball.y - ball.radius < paddle.y + paddle.height:
            return True
    return False


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if collision occurs, False otherwise
    """
    if not brick.exists:
        return False
        
    # Check if ball is within brick's x bounds
    if ball.x + ball.radius > brick.x and ball.x - ball.radius < brick.x + brick.width:
        # Check if ball is within brick's y bounds
        if ball.y + ball.radius > brick.y and ball.y - ball.radius < brick.y + brick.height:
            return True
    return False


def handle_collision(ball: Ball, paddle: Paddle, brick: Brick = None) -> None:
    """Handle collision response for the ball.

    Args:
        ball: The ball object
        paddle: The paddle object
        brick: The brick object (optional)
    """
    # Handle paddle collision
    if check_collision(ball, paddle):
        # Bounce vertically when hitting paddle
        ball.bounce(vertical=True)
        
        # Add some horizontal speed based on where the ball hits the paddle
        # Calculate relative hit position (-1 to 1)
        relative_intercept = ((paddle.x + paddle.width / 2) - ball.x) / (paddle.width / 2)
        # Adjust angle based on where the ball hits the paddle
        ball.dx = -relative_intercept * 5
        
    # Handle brick collision
    if brick and check_brick_collision(ball, brick):
        # Determine which side was hit
        # Calculate center positions
        ball_center_x = ball.x
        ball_center_y = ball.y
        brick_center_x = brick.x + brick.width / 2
        brick_center_y = brick.y + brick.height / 2
        
        # Calculate distances to edges
        left_dist = abs(ball_center_x - brick.x)
        right_dist = abs(ball_center_x - (brick.x + brick.width))
        top_dist = abs(ball_center_y - brick.y)
        bottom_dist = abs(ball_center_y - (brick.y + brick.height))
        
        # Find minimum distance to determine which side was hit
        min_dist = min(left_dist, right_dist, top_dist, bottom_dist)
        
        # Bounce based on which side was hit
        if min_dist == left_dist or min_dist == right_dist:
            ball.bounce(horizontal=True)
        else:
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
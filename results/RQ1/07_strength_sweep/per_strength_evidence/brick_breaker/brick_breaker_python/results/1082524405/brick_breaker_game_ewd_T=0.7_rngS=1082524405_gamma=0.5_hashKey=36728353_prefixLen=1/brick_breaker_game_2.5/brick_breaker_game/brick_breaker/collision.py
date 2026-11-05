"""Collision detection and response rules for the brick breaker game."""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def detect_collision(ball: Ball, paddle: Paddle) -> bool:
    """Detect if the ball collides with the paddle.
    
    Args:
        ball (Ball): The ball object.
        paddle (Paddle): The paddle object.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    ball_left, ball_top, ball_right, ball_bottom = ball.get_bounding_box()
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounding_box()
    
    # Check if the ball's bounding box intersects with the paddle's bounding box
    return (ball_left < paddle_right and
            ball_right > paddle_left and
            ball_top < paddle_bottom and
            ball_bottom > paddle_top)


def detect_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Detect if the ball collides with a brick.
    
    Args:
        ball (Ball): The ball object.
        brick (Brick): The brick object.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    if brick.is_destroyed():
        return False
        
    ball_left, ball_top, ball_right, ball_bottom = ball.get_bounding_box()
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounding_box()
    
    # Check if the ball's bounding box intersects with the brick's bounding box
    return (ball_left < brick_right and
            ball_right > brick_left and
            ball_top < brick_bottom and
            ball_bottom > brick_top)


def resolve_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Resolve the collision between the ball and the paddle.
    
    This function reverses the ball's vertical velocity when it hits the paddle,
    simulating a bounce off the paddle surface.
    
    Args:
        ball (Ball): The ball object.
        paddle (Paddle): The paddle object.
    """
    ball_left, ball_top, ball_right, ball_bottom = ball.get_bounding_box()
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounding_box()
    
    # Determine which side of the paddle was hit
    # Calculate distances to each edge
    dist_left = abs(ball_right - paddle_left)
    dist_right = abs(ball_left - paddle_right)
    dist_top = abs(ball_bottom - paddle_top)
    dist_bottom = abs(ball_top - paddle_bottom)
    
    # Find the minimum distance to determine the collision side
    min_dist = min(dist_left, dist_right, dist_top, dist_bottom)
    
    # Reverse vertical velocity on collision with paddle
    if min_dist == dist_top or min_dist == dist_bottom:
        ball.bounce(vertical=True)
    else:
        # Horizontal collision - could bounce off sides
        ball.bounce(horizontal=True)


def resolve_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Resolve the collision between the ball and a brick.
    
    This function destroys the brick and reverses the appropriate velocity
    component(s) depending on which side of the brick was hit.
    
    Args:
        ball (Ball): The ball object.
        brick (Brick): The brick object.
    """
    brick.destroy()
    
    ball_left, ball_top, ball_right, ball_bottom = ball.get_bounding_box()
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounding_box()
    
    # Calculate distances to each edge of the brick
    dist_left = abs(ball_right - brick_left)
    dist_right = abs(ball_left - brick_right)
    dist_top = abs(ball_bottom - brick_top)
    dist_bottom = abs(ball_top - brick_bottom)
    
    # Find the minimum distance to determine the collision side
    min_dist = min(dist_left, dist_right, dist_top, dist_bottom)
    
    # Reverse appropriate velocity based on collision side
    if min_dist == dist_top or min_dist == dist_bottom:
        ball.bounce(vertical=True)
    else:
        ball.bounce(horizontal=True)
"""
Collision detection module for the Brick Breaker game.

This module provides functions to detect collisions between game objects
and determine appropriate responses.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def detect_collision(obj1: Union[Ball, Paddle, Brick], 
                     obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Detect if two game objects are colliding.
    
    This function uses axis-aligned bounding box (AABB) collision detection
    to determine if two objects overlap.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        True if the objects are colliding, False otherwise
    """
    # Get bounding rectangles for both objects
    rect1 = obj1.get_rect()
    rect2 = obj2.get_rect()
    
    # Extract coordinates and dimensions
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check for collision using AABB method
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function updates the ball's direction when it collides with the paddle
    based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Get the bounding rectangles
    ball_rect = ball.get_rect()
    paddle_rect = paddle.get_rect()
    
    # Calculate collision sides
    ball_left, ball_top, ball_width, ball_height = ball_rect
    ball_right = ball_left + ball_width
    ball_bottom = ball_top + ball_height
    
    paddle_left, paddle_top, paddle_width, paddle_height = paddle_rect
    paddle_right = paddle_left + paddle_width
    paddle_bottom = paddle_top + paddle_height
    
    # Determine which side of the paddle was hit
    # Calculate overlap on each axis
    left_overlap = ball_right - paddle_left
    right_overlap = paddle_right - ball_left
    top_overlap = ball_bottom - paddle_top
    bottom_overlap = paddle_bottom - ball_top
    
    # Find the smallest overlap to determine collision side
    overlaps = [
        (left_overlap, 'left'),
        (right_overlap, 'right'),
        (top_overlap, 'top'),
        (bottom_overlap, 'bottom')
    ]
    
    # Sort by overlap size (smallest first)
    overlaps.sort(key=lambda x: x[0])
    
    # Get the smallest overlap direction
    _, collision_side = overlaps[0]
    
    # Apply bounce based on collision side
    if collision_side in ['top', 'bottom']:
        ball.bounce(vertical=True)
    elif collision_side in ['left', 'right']:
        ball.bounce(horizontal=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and bounces the ball when they collide.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    if not brick.destroyed:
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (in this simple version, always bounce vertically)
        ball.bounce(vertical=True)
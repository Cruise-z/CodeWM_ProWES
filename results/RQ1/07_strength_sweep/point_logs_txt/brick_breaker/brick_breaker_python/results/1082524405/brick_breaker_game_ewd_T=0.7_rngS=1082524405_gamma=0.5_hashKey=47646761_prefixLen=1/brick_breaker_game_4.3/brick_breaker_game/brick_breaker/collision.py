"""
Collision detection module for the Brick Breaker game.

This module provides functions to detect collisions between game objects
and determine appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def detect_collision(obj1: object, obj2: object) -> bool:
    """
    Detect if two objects collide based on their bounding boxes.
    
    This function checks if the bounding boxes of two objects overlap.
    It supports objects that have a 'get_bounds()' method returning
    a tuple of (x, y, width, height).
    
    Args:
        obj1: First object with get_bounds() method
        obj2: Second object with get_bounds() method
        
    Returns:
        True if the objects' bounding boxes overlap, False otherwise
    """
    # Get bounding boxes for both objects
    bounds1 = obj1.get_bounds()
    bounds2 = obj2.get_bounds()
    
    # Extract coordinates and dimensions
    x1, y1, w1, h1 = bounds1
    x2, y2, w2, h2 = bounds2
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.
    
    This function determines the collision direction and updates the ball's
    velocity accordingly to simulate bouncing off the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Get bounding boxes
    ball_bounds = ball.get_bounds()
    paddle_bounds = paddle.get_bounds()
    
    # Calculate centers
    ball_center_x = ball_bounds[0] + ball_bounds[2] / 2
    ball_center_y = ball_bounds[1] + ball_bounds[3] / 2
    paddle_center_x = paddle_bounds[0] + paddle_bounds[2] / 2
    paddle_center_y = paddle_bounds[1] + paddle_bounds[3] / 2
    
    # Determine collision side based on relative positions
    # Calculate distances from ball center to paddle edges
    left_distance = abs(ball_center_x - paddle_bounds[0])
    right_distance = abs(ball_center_x - (paddle_bounds[0] + paddle_bounds[2]))
    top_distance = abs(ball_center_y - paddle_bounds[1])
    bottom_distance = abs(ball_center_y - (paddle_bounds[1] + paddle_bounds[3]))
    
    # Find minimum distance
    min_distance = min(left_distance, right_distance, top_distance, bottom_distance)
    
    # Determine which side was hit
    if min_distance == top_distance:
        # Hit from top - bounce vertically
        ball.bounce('vertical')
    elif min_distance == bottom_distance:
        # Hit from bottom - bounce vertically
        ball.bounce('vertical')
    elif min_distance == left_distance:
        # Hit from left - bounce horizontally
        ball.bounce('horizontal')
    else:  # min_distance == right_distance
        # Hit from right - bounce horizontally
        ball.bounce('horizontal')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    This function determines the collision direction and updates the ball's
    velocity accordingly, then destroys the brick.
    
    Args:
        ball: The ball object
        brick: The brick object to destroy
    """
    # Get bounding boxes
    ball_bounds = ball.get_bounds()
    brick_bounds = brick.get_bounds()
    
    # Calculate centers
    ball_center_x = ball_bounds[0] + ball_bounds[2] / 2
    ball_center_y = ball_bounds[1] + ball_bounds[3] / 2
    brick_center_x = brick_bounds[0] + brick_bounds[2] / 2
    brick_center_y = brick_bounds[1] + brick_bounds[3] / 2
    
    # Determine collision side based on relative positions
    # Calculate distances from ball center to brick edges
    left_distance = abs(ball_center_x - brick_bounds[0])
    right_distance = abs(ball_center_x - (brick_bounds[0] + brick_bounds[2]))
    top_distance = abs(ball_center_y - brick_bounds[1])
    bottom_distance = abs(ball_center_y - (brick_bounds[1] + brick_bounds[3]))
    
    # Find minimum distance
    min_distance = min(left_distance, right_distance, top_distance, bottom_distance)
    
    # Determine which side was hit
    if min_distance == top_distance or min_distance == bottom_distance:
        # Hit from top or bottom - bounce vertically
        ball.bounce('vertical')
    else:
        # Hit from left or right - bounce horizontally
        ball.bounce('horizontal')
    
    # Destroy the brick
    brick.destroy()
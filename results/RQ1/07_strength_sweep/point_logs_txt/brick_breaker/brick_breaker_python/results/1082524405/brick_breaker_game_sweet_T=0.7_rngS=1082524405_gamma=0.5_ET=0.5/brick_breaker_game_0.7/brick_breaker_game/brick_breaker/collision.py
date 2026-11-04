"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide based on their bounding boxes.
    
    Args:
        entity1: First entity (Ball, Paddle, or Brick)
        entity2: Second entity (Ball, Paddle, or Brick)
        
    Returns:
        True if the entities collide, False otherwise
    """
    # Get bounding boxes for both entities
    bounds1 = entity1.get_bounds()
    bounds2 = entity2.get_bounds()
    
    # Unpack bounding box coordinates
    left1, top1, right1, bottom1 = bounds1
    left2, top2, right2, bottom2 = bounds2
    
    # Check if rectangles overlap
    return (left1 < right2 and 
            right1 > left2 and 
            top1 < bottom2 and 
            bottom1 > top2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce when hitting the paddle
    ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple vertical bounce)
    ball.bounce(vertical=True)
"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses, such as ball bouncing.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from typing import Union


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """
    Check if the ball collides with another object (paddle or brick).
    
    Args:
        ball (Ball): The ball object to check collision for
        other (Union[Paddle, Brick]): The other object to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """
    Handle collision response for the ball with another object.
    
    This function determines the appropriate bouncing behavior based on 
    the collision type and updates the ball's velocity accordingly.
    
    Args:
        ball (Ball): The ball object involved in collision
        other (Union[Paddle, Brick]): The object the ball collided with
    """
    # Get the collision rectangle and ball center for precise collision detection
    ball_rect = ball.rect
    other_rect = other.rect
    
    # Calculate overlap in both directions
    dx = ball.x - (other_rect.left + other_rect.width / 2)
    dy = ball.y - (other_rect.top + other_rect.height / 2)
    
    # Calculate half-widths and half-heights
    ball_half_width = ball.radius
    ball_half_height = ball.radius
    other_half_width = other_rect.width / 2
    other_half_height = other_rect.height / 2
    
    # Calculate overlap distances
    overlap_x = ball_half_width + other_half_width - abs(dx)
    overlap_y = ball_half_height + other_half_height - abs(dy)
    
    # Determine which axis has less overlap
    if overlap_x >= overlap_y:
        # Vertical collision (top or bottom)
        if dy > 0:
            # Ball hit from top
            ball.bounce(vertical=True)
        else:
            # Ball hit from bottom
            ball.bounce(vertical=True)
    else:
        # Horizontal collision (left or right)
        if dx > 0:
            # Ball hit from left
            ball.bounce(horizontal=True)
        else:
            # Ball hit from right
            ball.bounce(horizontal=True)
"""
Collision detection and response rules for the brick breaker game.

This module provides pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """
    Check if the ball collides with a paddle or brick.
    
    Args:
        ball: The ball object to check collision for
        other: The paddle or brick object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Create rectangles for collision detection
    ball_rect = type('Rect', (), {
        'x': ball.x - ball.radius,
        'y': ball.y - ball.radius,
        'width': ball.radius * 2,
        'height': ball.radius * 2
    })()
    
    other_rect = type('Rect', (), {
        'x': other.x,
        'y': other.y,
        'width': other.width,
        'height': other.height
    })()
    
    # Simple rectangle collision detection
    return (
        ball_rect.x < other_rect.x + other_rect.width and
        ball_rect.x + ball_rect.width > other_rect.x and
        ball_rect.y < other_rect.y + other_rect.height and
        ball_rect.y + ball_rect.height > other_rect.y
    )


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """
    Handle collision response for the ball.
    
    Args:
        ball: The ball object that collided
        other: The paddle or brick object that was hit
    """
    # Determine collision side
    ball_center_x = ball.x
    ball_center_y = ball.y
    other_center_x = other.x + other.width / 2
    other_center_y = other.y + other.height / 2
    
    # Calculate relative positions
    dx = ball_center_x - other_center_x
    dy = ball_center_y - other_center_y
    
    # Determine which side was hit based on the relative positions
    # We assume the ball is a circle and calculate the collision normal
    if abs(dx) > abs(dy):
        # Horizontal collision (left or right side)
        ball.bounce(horizontal=True)
    else:
        # Vertical collision (top or bottom side)
        ball.bounce(vertical=True)
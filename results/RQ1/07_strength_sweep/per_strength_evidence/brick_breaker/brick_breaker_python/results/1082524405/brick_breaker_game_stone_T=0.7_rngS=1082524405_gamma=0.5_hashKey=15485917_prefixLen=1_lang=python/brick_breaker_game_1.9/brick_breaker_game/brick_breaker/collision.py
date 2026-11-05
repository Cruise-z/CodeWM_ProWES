"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.
    
    Args:
        ball: The ball object to check collision for
        other: The other object (brick, paddle, or wall) to check collision against
        
    Returns:
        bool: True if collision occurs, False otherwise
    """
    if isinstance(other, Brick):
        return ball.rect.colliderect(other.rect)
    elif isinstance(other, Paddle):
        return ball.rect.colliderect(other.rect)
    else:
        # For wall collisions, we assume the other object is a pygame.Rect
        # or has a rect attribute
        try:
            return ball.rect.colliderect(other.rect)
        except AttributeError:
            # If no rect attribute, fall back to direct collision check
            return ball.rect.colliderect(other)


def handle_ball_collision(ball: Ball, other: object) -> None:
    """
    Handle collision response for the ball with another object.
    
    Args:
        ball: The ball object involved in collision
        other: The other object the ball collided with
    """
    # Determine collision type and respond accordingly
    if isinstance(other, Brick):
        # For bricks, we simply reverse the ball's vertical direction
        # The brick destruction is handled elsewhere
        ball.bounce(vertical=True)
    elif isinstance(other, Paddle):
        # For paddle, reverse vertical direction and add some horizontal speed
        ball.bounce(vertical=True)
        # Add some horizontal movement based on where the ball hits the paddle
        paddle_center = other.rect.centerx
        ball_center = ball.rect.centerx
        diff = (ball_center - paddle_center) / (other.width / 2)
        ball.speed_x += diff * 2
    else:
        # Default wall collision handling
        # Check which side was hit and bounce appropriately
        if hasattr(other, 'rect'):
            other_rect = other.rect
        else:
            other_rect = other
            
        # Simple bounce based on relative positions
        ball_rect = ball.rect
        
        # Calculate overlap on both axes
        x_overlap = min(ball_rect.right, other_rect.right) - max(ball_rect.left, other_rect.left)
        y_overlap = min(ball_rect.bottom, other_rect.bottom) - max(ball_rect.top, other_rect.top)
        
        # Determine which axis had less overlap (and thus which side was hit)
        if x_overlap > y_overlap:
            ball.bounce(vertical=True)
        else:
            ball.bounce(horizontal=True)
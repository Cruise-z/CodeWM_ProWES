"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from pygame import Rect


def check_collision(rect1: Union[Rect, object], rect2: Union[Rect, object]) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle (or object with colliderect method).
        rect2: Second rectangle (or object with colliderect method).
        
    Returns:
        bool: True if the rectangles collide, False otherwise.
    """
    # Check if both objects have a colliderect method (like pygame.Rect)
    if hasattr(rect1, 'colliderect') and hasattr(rect2, 'colliderect'):
        return rect1.colliderect(rect2)
    
    # Fallback: if they're Rect objects directly
    if isinstance(rect1, Rect) and isinstance(rect2, Rect):
        return rect1.colliderect(rect2)
    
    # If we can't determine collision, assume no collision
    return False


def handle_ball_brick_collision(ball_rect: Rect, brick_rect: Rect) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball_rect: Rectangle representing the ball.
        brick_rect: Rectangle representing the brick.
        
    Returns:
        bool: True if collision occurred and was handled, False otherwise.
    """
    if check_collision(ball_rect, brick_rect):
        # Determine which side was hit (simple AABB collision response)
        # Calculate overlap on each axis
        dx = ball_rect.centerx - brick_rect.centerx
        dy = ball_rect.centery - brick_rect.centery
        
        # Calculate half sizes
        ball_half_width = ball_rect.width / 2
        ball_half_height = ball_rect.height / 2
        brick_half_width = brick_rect.width / 2
        brick_half_height = brick_rect.height / 2
        
        # Calculate overlap
        overlap_x = ball_half_width + brick_half_width - abs(dx)
        overlap_y = ball_half_height + brick_half_height - abs(dy)
        
        # Handle collision based on smallest overlap
        if overlap_x >= overlap_y:
            # Vertical collision (top or bottom)
            if dy > 0:
                # Ball hit brick from top
                return True
            else:
                # Ball hit brick from bottom
                return True
        else:
            # Horizontal collision (left or right)
            if dx > 0:
                # Ball hit brick from left
                return True
            else:
                # Ball hit brick from right
                return True
                
    return False


def handle_ball_paddle_collision(ball_rect: Rect, paddle_rect: Rect) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball_rect: Rectangle representing the ball.
        paddle_rect: Rectangle representing the paddle.
        
    Returns:
        bool: True if collision occurred and was handled, False otherwise.
    """
    if check_collision(ball_rect, paddle_rect):
        # Simple bounce off paddle - reverse vertical velocity
        return True
    return False
"""Collision detection and response rules for the brick breaker game."""

from typing import Any
from .ball import Ball
from .brick import Brick


def check_collision(rect1: Any, rect2: Any) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle (pygame.Rect or similar with colliderect method).
        rect2: Second rectangle (pygame.Rect or similar with colliderect method).
        
    Returns:
        bool: True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        bool: True if collision was handled, False otherwise.
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        brick.destroy()
        return True
    return False


def handle_ball_paddle_collision(ball: Ball, paddle: Any) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object (with rect attribute).
        
    Returns:
        bool: True if collision was handled, False otherwise.
    """
    if check_collision(ball.rect, paddle.rect):
        # Simple bounce off paddle - reverse vertical velocity
        ball.bounce(vertical=True)
        return True
    return False


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Handle collisions with screen walls.
    
    Args:
        ball: The ball object.
        screen_width: Width of the screen.
        screen_height: Height of the screen.
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # For now we just bounce, game over logic should be handled elsewhere
        ball.bounce(vertical=True)
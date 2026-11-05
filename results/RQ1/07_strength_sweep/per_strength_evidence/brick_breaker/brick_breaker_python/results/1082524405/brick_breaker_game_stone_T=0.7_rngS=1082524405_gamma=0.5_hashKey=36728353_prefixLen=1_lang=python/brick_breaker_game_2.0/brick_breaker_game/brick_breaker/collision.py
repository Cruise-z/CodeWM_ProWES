"""
Collision detection and response for the brick breaker game.

This module implements pure collision rules used by the game entities
to detect and respond to collisions between game objects.
"""

import pygame
from typing import Union


def check_collision(obj1: Union[pygame.Rect, object], obj2: Union[pygame.Rect, object]) -> bool:
    """
    Check if two objects collide.

    Args:
        obj1: First object (either pygame.Rect or object with rect attribute)
        obj2: Second object (either pygame.Rect or object with rect attribute)

    Returns:
        bool: True if the objects collide, False otherwise
    """
    # Get rectangles from objects
    rect1 = getattr(obj1, 'rect', obj1)
    rect2 = getattr(obj2, 'rect', obj2)
    
    # Check for collision
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: object, paddle: object) -> None:
    """
    Handle collision between ball and paddle.

    Args:
        ball: Ball object with rect attribute
        paddle: Paddle object with rect attribute
    """
    # Check if ball collides with paddle
    if check_collision(ball, paddle):
        # Reverse vertical direction to bounce the ball
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: object, brick: object) -> bool:
    """
    Handle collision between ball and brick.

    Args:
        ball: Ball object with rect attribute
        brick: Brick object with rect attribute

    Returns:
        bool: True if brick was destroyed, False otherwise
    """
    # Check if ball collides with brick
    if check_collision(ball, brick):
        # Destroy the brick
        brick.destroy()
        
        # Reverse vertical direction to bounce the ball
        ball.bounce(vertical=True)
        
        return True
    return False


def handle_wall_collisions(ball: object, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.

    Args:
        ball: Ball object with rect attribute
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Get ball rectangle
    ball_rect = ball.rect
    
    # Check left and right wall collisions
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Check top wall collision
    if ball_rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Check bottom wall collision (lose condition)
    if ball_rect.bottom >= screen_height:
        # In a real game this would trigger a game over
        pass
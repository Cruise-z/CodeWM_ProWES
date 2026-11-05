"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Tuple


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle
        rect2: Second rectangle

    Returns:
        True if rectangles intersect, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce angle based on where ball hits paddle
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        
        # Calculate offset from center (-1 to 1)
        offset = (ball_center - paddle_center) / (paddle.width / 2)
        
        # Adjust bounce angle (more extreme angles at edges)
        new_angle = offset * 0.8  # Max angle deviation of 0.8 radians
        
        # Bounce vertically and adjust horizontal direction
        ball.bounce(vertical=True)
        
        # Modify horizontal speed based on where it hit the paddle
        ball.speed[0] = new_angle * 5.0


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if brick was destroyed, False otherwise
    """
    if not brick.is_destroyed and check_collision(ball.rect, brick.rect):
        # Simple bounce off brick
        ball.bounce(horizontal=True, vertical=True)
        
        # Destroy the brick
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.

    Args:
        ball: The ball object
        screen_width: Width of the screen
        screen_height: Height of the screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce(vertical=True)
"""
Collision detection and response rules for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> bool:
    """
    Handle collision between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        True if a collision occurred, False otherwise
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce angle based on where the ball hits the paddle
        # Get the relative position of the ball on the paddle (0.0 to 1.0)
        relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
        
        # Calculate the bounce angle (between -60 and 60 degrees)
        bounce_angle = relative_intersect_x * 60
        
        # Adjust ball speed based on bounce angle
        # We'll keep the magnitude the same but change direction
        ball_speed = (ball.speed_x**2 + ball.speed_y**2)**0.5
        
        # Calculate new speeds based on bounce angle
        ball.speed_x = -relative_intersect_x * ball_speed
        ball.speed_y = -abs(ball.speed_y)  # Always bounce upward
        
        return True
    return False


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        True if a collision occurred and brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball.rect, brick.rect):
        # Simple bounce - reverse vertical direction
        ball.bounce(vertical=True)
        brick.destroy()
        return True
    return False


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.

    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose life)
    if ball.rect.bottom >= screen_height:
        # Reset ball position
        ball.x = screen_width // 2
        ball.y = screen_height // 2
        ball.speed_x = 5.0
        ball.speed_y = -5.0
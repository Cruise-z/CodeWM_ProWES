"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when the ball
interacts with other game entities such as bricks, the paddle, and walls.
"""

import pygame
from typing import Tuple, Optional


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


def handle_wall_collisions(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between the ball and game walls.

    Args:
        ball: The ball object to check collisions for
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce('vertical')


def handle_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> bool:
    """
    Handle collision between the ball and the paddle.

    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision with

    Returns:
        True if a collision occurred, False otherwise
    """
    if check_collision(ball.rect, paddle.rect):
        # Calculate bounce angle based on where the ball hits the paddle
        # This creates a more realistic bounce effect
        relative_x = (paddle.x + paddle.width / 2) - ball.x
        normalized_relative_x = relative_x / (paddle.width / 2)
        ball.speed_x = -normalized_relative_x * abs(ball.speed_x)
        ball.speed_y = -abs(ball.speed_y)  # Always bounce upward
        return True
    return False


def handle_brick_collision(ball: 'Ball', brick: 'Brick') -> Optional[bool]:
    """
    Handle collision between the ball and a brick.

    Args:
        ball: The ball object to check collision for
        brick: The brick object to check collision with

    Returns:
        True if the brick was destroyed, None if no collision occurred
    """
    if brick.destroyed:
        return None
        
    if check_collision(ball.rect, brick.rect):
        # Determine bounce direction based on which side of the brick was hit
        # This is a simplified approach - could be enhanced for better accuracy
        ball.bounce('vertical')  # Default bounce
        return brick.destroy()
    
    return None
"""
Collision detection and response rules for the Brick Breaker game.

This module provides pure collision detection functions used by the game
to determine when entities interact with each other.
"""

import pygame
from typing import Any


def check_collision(entity1: Any, entity2: Any) -> bool:
    """
    Check if two entities collide based on their rectangles.

    Args:
        entity1: First entity with a rect attribute
        entity2: Second entity with a rect attribute

    Returns:
        True if the entities collide, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision between ball and paddle.

    This function modifies the ball's direction when it collides with the paddle.
    It also ensures the ball doesn't get stuck inside the paddle.

    Args:
        ball: The ball entity
        paddle: The paddle entity
    """
    # Check if ball is colliding with paddle
    if check_collision(ball, paddle):
        # Reverse the ball's vertical direction
        ball.bounce(vertical=True)
        
        # Adjust ball position to prevent getting stuck
        if ball.speed_y > 0:  # Ball moving downward
            ball.rect.bottom = paddle.rect.top


def handle_ball_brick_collision(ball: Any, brick: Any) -> bool:
    """
    Handle collision between ball and brick.

    This function checks for collision and destroys the brick if hit.
    It also updates the ball's direction based on how it hit the brick.

    Args:
        ball: The ball entity
        brick: The brick entity

    Returns:
        True if the brick was destroyed, False otherwise
    """
    # Check if ball is colliding with brick
    if check_collision(ball, brick) and not brick.is_destroyed:
        # Destroy the brick
        brick.destroy()
        
        # Determine bounce direction based on collision side
        # Get the center positions
        ball_center_x = ball.rect.centerx
        ball_center_y = ball.rect.centery
        brick_center_x = brick.rect.centerx
        brick_center_y = brick.rect.centery
        
        # Calculate relative positions
        dx = ball_center_x - brick_center_x
        dy = ball_center_y - brick_center_y
        
        # Determine which side was hit
        if abs(dx) > abs(dy):
            # Horizontal collision (left or right side)
            ball.bounce(horizontal=True)
        else:
            # Vertical collision (top or bottom side)
            ball.bounce(vertical=True)
        
        return True
    
    return False


def handle_wall_collision(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between ball and game walls.

    This function reverses the ball's direction when it hits the screen edges.

    Args:
        ball: The ball entity
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a full implementation, this would trigger a game over state
        # For now, we just bounce to keep the simulation going
        ball.bounce(vertical=True)
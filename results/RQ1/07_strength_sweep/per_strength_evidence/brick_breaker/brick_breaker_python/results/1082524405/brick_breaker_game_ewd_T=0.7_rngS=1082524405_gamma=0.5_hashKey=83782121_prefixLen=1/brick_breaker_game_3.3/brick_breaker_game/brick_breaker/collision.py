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
        # Reverse vertical direction to bounce the ball
        ball.bounce(vertical=True)
        
        # Adjust ball position to prevent getting stuck
        if ball.speed_y > 0:  # If ball is moving downward
            ball.rect.bottom = paddle.rect.top


def handle_ball_brick_collision(ball: Any, brick: Any) -> bool:
    """
    Handle collision between ball and brick.

    This function handles the collision response when the ball hits a brick,
    including destroying the brick and changing the ball's direction.

    Args:
        ball: The ball entity
        brick: The brick entity

    Returns:
        True if the brick was destroyed, False otherwise
    """
    # Check if ball is colliding with brick
    if check_collision(ball, brick) and not brick.is_destroyed:
        # Determine which side of the brick was hit
        # Calculate the overlap on each axis
        dx1 = ball.rect.right - brick.rect.left
        dy1 = ball.rect.bottom - brick.rect.top
        dx2 = brick.rect.right - ball.rect.left
        dy2 = brick.rect.bottom - ball.rect.top
        
        # Find the smallest overlap to determine collision side
        if dx1 < dx2 and dx1 < dy1 and dx1 < dy2:
            # Collision on the left side
            ball.bounce(horizontal=True)
        elif dx2 < dy1 and dx2 < dy2:
            # Collision on the right side
            ball.bounce(horizontal=True)
        elif dy1 < dy2:
            # Collision on the top side
            ball.bounce(vertical=True)
        else:
            # Collision on the bottom side
            ball.bounce(vertical=True)
        
        # Destroy the brick
        brick.destroy()
        return True
    
    return False
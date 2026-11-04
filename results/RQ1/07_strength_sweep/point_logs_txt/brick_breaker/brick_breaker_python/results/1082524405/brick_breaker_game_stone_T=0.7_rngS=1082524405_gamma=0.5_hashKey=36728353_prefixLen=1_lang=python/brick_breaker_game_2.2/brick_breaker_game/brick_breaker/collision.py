"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Check if two game objects collide.

    Args:
        obj1: First game object (Ball, Paddle, or Brick).
        obj2: Second game object (Ball, Paddle, or Brick).

    Returns:
        bool: True if the objects collide, False otherwise.
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.

    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_collision(ball, paddle):
        # Calculate bounce angle based on where the ball hits the paddle
        paddle_center = paddle.get_center_x()
        ball_center = ball.position[0]
        
        # Determine bounce direction
        if ball_center < paddle_center:
            # Ball hits left side of paddle
            ball.bounce(horizontal=True)
        elif ball_center > paddle_center:
            # Ball hits right side of paddle
            ball.bounce(horizontal=True)
        else:
            # Ball hits center of paddle
            ball.bounce(vertical=True)
            
        # Ensure ball moves upward after hitting paddle
        if ball.velocity[1] > 0:
            ball.velocity[1] *= -1


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between ball and brick.

    Args:
        ball: The ball object.
        brick: The brick object.

    Returns:
        bool: True if the brick was destroyed, False otherwise.
    """
    if not brick.destroyed and check_collision(ball, brick):
        # Simple bounce when hitting brick
        ball.bounce(vertical=True)
        
        # Destroy the brick
        brick.destroy()
        return True
        
    return False
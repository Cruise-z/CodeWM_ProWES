"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def detect_collision(obj1: Union[Ball, Paddle, Brick], 
                     obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Detect if two game objects are colliding.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if the objects are colliding, False otherwise
    """
    rect1 = obj1.get_rect()
    rect2 = obj2.get_rect()
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    if detect_collision(ball, paddle):
        # Bounce the ball vertically when hitting the paddle
        ball.bounce('vertical')
        
        # Add some angle based on where the ball hits the paddle
        # Calculate relative position of ball to paddle center (-1 to 1)
        paddle_center = paddle.x
        ball_center = ball.x
        relative_intercept = (ball_center - paddle_center) / (paddle.width / 2)
        
        # Modify vertical velocity based on hit position
        # Speed up slightly and change direction
        ball.velocity_y = -abs(ball.velocity_y)
        ball.velocity_x += relative_intercept * 2


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        bool: True if the brick was destroyed, False otherwise
    """
    if not brick.destroyed and detect_collision(ball, brick):
        # Determine which side was hit for proper bouncing
        brick_rect = brick.get_rect()
        ball_rect = ball.get_rect()
        
        # Calculate overlap on each axis
        overlap_x = min(ball_rect.right - brick_rect.left, brick_rect.right - ball_rect.left)
        overlap_y = min(ball_rect.bottom - brick_rect.top, brick_rect.bottom - ball_rect.top)
        
        # Decide which axis to bounce off based on smaller overlap
        if overlap_x < overlap_y:
            ball.bounce('horizontal')
        else:
            ball.bounce('vertical')
            
        # Destroy the brick
        brick.destroy()
        return True
        
    return False


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Handle collisions with screen walls.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('horizontal')
        
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('vertical')
        
    # Bottom wall (lose condition)
    if ball.y + ball.radius >= screen_height:
        # Reset ball position for simplicity
        ball.reset_position(screen_width // 2, screen_height // 2)
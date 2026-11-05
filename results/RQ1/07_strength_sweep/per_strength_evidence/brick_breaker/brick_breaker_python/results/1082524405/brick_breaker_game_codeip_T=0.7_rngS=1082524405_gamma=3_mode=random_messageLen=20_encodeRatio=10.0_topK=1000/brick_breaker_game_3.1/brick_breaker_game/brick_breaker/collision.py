"""Collision detection and response rules for the Brick Breaker game."""

from typing import Any
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Any, obj2: Any) -> bool:
    """Check if two objects collide based on their rectangles.
    
    Args:
        obj1: First object with a rect attribute
        obj2: Second object with a rect attribute
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between the ball and the paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Simple bounce based on where the ball hits the paddle
    # Calculate the relative position of the ball on the paddle (0.0 to 1.0)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
    
    # Calculate bounce angle (between -60 and 60 degrees)
    bounce_angle = relative_intersect_x * 60
    
    # Convert angle to radians and calculate new speeds
    import math
    angle_rad = math.radians(bounce_angle)
    
    # Adjust speed to keep total speed constant
    current_speed = (ball.speed_x ** 2 + ball.speed_y ** 2) ** 0.5
    ball.speed_x = -current_speed * math.sin(angle_rad)
    ball.speed_y = -current_speed * math.cos(angle_rad)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between the ball and a brick.
    
    This function updates the ball's trajectory and marks the brick as destroyed.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    if brick.is_destroyed():
        return False
    
    # Determine which side was hit (simple approach)
    # Calculate centers
    ball_center_x = ball.rect.centerx
    ball_center_y = ball.rect.centery
    brick_center_x = brick.rect.centerx
    brick_center_y = brick.rect.centery
    
    # Calculate overlap on each axis
    dx = abs(ball_center_x - brick_center_x)
    dy = abs(ball_center_y - brick_center_y)
    
    # Determine which side was hit based on overlap
    if dx > dy:
        # Hit from left or right
        ball.bounce(horizontal=True)
    else:
        # Hit from top or bottom
        ball.bounce(vertical=True)
    
    # Destroy the brick
    brick.destroy()
    return True


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Handle collisions with the walls of the game area.
    
    This function reverses the ball's direction when it hits the walls.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right walls
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this would trigger a game over
        # For now, just bounce vertically
        ball.bounce(vertical=True)
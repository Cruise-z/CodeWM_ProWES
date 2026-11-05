"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.
    
    Args:
        ball (Ball): The ball object.
        paddle (Paddle): The paddle object.
        
    Returns:
        bool: True if the ball collides with the paddle, False otherwise.
    """
    # Create rectangles for collision detection
    ball_rect = type('Rect', (), {
        'x': ball.x - ball.radius,
        'y': ball.y - ball.radius,
        'width': ball.radius * 2,
        'height': ball.radius * 2,
        'colliderect': lambda other: (
            ball.x - ball.radius < other.x + other.width and
            ball.x + ball.radius > other.x and
            ball.y - ball.radius < other.y + other.height and
            ball.y + ball.radius > other.y
        )
    })()
    
    paddle_rect = type('Rect', (), {
        'x': paddle.x,
        'y': paddle.y,
        'width': paddle.width,
        'height': paddle.height,
        'colliderect': lambda other: (
            paddle.x < other.x + other.width and
            paddle.x + paddle.width > other.x and
            paddle.y < other.y + other.height and
            paddle.y + paddle.height > other.y
        )
    })()
    
    return ball_rect.colliderect(paddle_rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.
    
    Args:
        ball (Ball): The ball object.
        brick (Brick): The brick object.
        
    Returns:
        bool: True if the ball collides with the brick, False otherwise.
    """
    if not brick.is_alive:
        return False
        
    # Create rectangles for collision detection
    ball_rect = type('Rect', (), {
        'x': ball.x - ball.radius,
        'y': ball.y - ball.radius,
        'width': ball.radius * 2,
        'height': ball.radius * 2,
        'colliderect': lambda other: (
            ball.x - ball.radius < other.x + other.width and
            ball.x + ball.radius > other.x and
            ball.y - ball.radius < other.y + other.height and
            ball.y + ball.radius > other.y
        )
    })()
    
    brick_rect = type('Rect', (), {
        'x': brick.x,
        'y': brick.y,
        'width': brick.width,
        'height': brick.height,
        'colliderect': lambda other: (
            brick.x < other.x + other.width and
            brick.x + brick.width > other.x and
            brick.y < other.y + other.height and
            brick.y + brick.height > other.y
        )
    })()
    
    return ball_rect.colliderect(brick_rect)


def handle_collision(ball: Ball, paddle: Paddle, brick: Brick = None) -> None:
    """Handle collision response for the ball.
    
    Args:
        ball (Ball): The ball object.
        paddle (Paddle): The paddle object.
        brick (Brick, optional): The brick object if collision is with a brick.
    """
    if brick is not None and brick.is_alive:
        # Handle brick collision
        # Simple bounce when hitting a brick
        ball.bounce('vertical')
        brick.destroy()
    else:
        # Handle paddle collision
        # Calculate bounce angle based on where ball hits paddle
        paddle_center = paddle.x + paddle.width / 2
        ball_center = ball.x
        offset = (ball_center - paddle_center) / (paddle.width / 2)
        
        # Adjust bounce angle
        ball.velocity_x = offset * 5  # Horizontal speed based on hit position
        ball.velocity_y = -abs(ball.velocity_y)  # Always bounce upward
"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure collision rules that determine when game entities
interact with each other and how they should respond.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(rect1: Union[Ball, Paddle, Brick], rect2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two rectangles collide with each other.

    Args:
        rect1: First rectangle (could be Ball, Paddle, or Brick)
        rect2: Second rectangle (could be Ball, Paddle, or Brick)

    Returns:
        True if the rectangles collide, False otherwise
    """
    return rect1.rect.colliderect(rect2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.

    When the ball hits the paddle, it bounces vertically.
    The horizontal direction depends on where the ball hits the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Check if the ball is moving downward and has collided with the paddle
    if ball.speed[1] > 0 and check_collision(ball, paddle):
        # Bounce the ball upward
        ball.bounce('vertical')
        
        # Adjust horizontal direction based on where the ball hits the paddle
        # Calculate relative hit position (-1.0 to 1.0)
        relative_intercept_x = (ball.rect.centerx - paddle.rect.centerx) / (paddle.width / 2)
        
        # Modify horizontal speed based on hit position
        # Ensure we don't make the ball go straight up or down
        ball.speed[0] = relative_intercept_x * abs(ball.speed[0])


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.

    When the ball hits a brick, the brick is destroyed and the ball bounces.

    Args:
        ball: The ball object
        brick: The brick object
    """
    if not brick.destroyed and check_collision(ball, brick):
        # Destroy the brick
        brick.destroy()
        
        # Determine bounce direction based on which side was hit
        # Get the center points of both objects
        ball_center_x, ball_center_y = ball.rect.center
        brick_center_x, brick_center_y = brick.rect.center
        
        # Calculate differences
        dx = ball_center_x - brick_center_x
        dy = ball_center_y - brick_center_y
        
        # Determine which side was hit based on the greatest difference
        if abs(dx) > abs(dy):
            # Hit from left or right
            ball.bounce('horizontal')
        else:
            # Hit from top or bottom
            ball.bounce('vertical')


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with the game walls.

    When the ball hits the left, right, or top wall, it bounces.
    When it hits the bottom wall, the game is over.

    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left wall collision
    if ball.rect.left <= 0:
        ball.bounce('horizontal')
        ball.rect.left = 0
        
    # Right wall collision
    if ball.rect.right >= screen_width:
        ball.bounce('horizontal')
        ball.rect.right = screen_width
        
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
        ball.rect.top = 0
        
    # Bottom wall collision (game over condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce('vertical')
        ball.rect.bottom = screen_height
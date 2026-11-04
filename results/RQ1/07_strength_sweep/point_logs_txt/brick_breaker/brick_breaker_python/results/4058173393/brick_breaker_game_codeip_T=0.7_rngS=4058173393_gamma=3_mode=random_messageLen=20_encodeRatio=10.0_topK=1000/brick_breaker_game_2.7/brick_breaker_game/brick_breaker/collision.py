"""Collision detection and response logic for the Brick Breaker game."""

from typing import Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.

    Args:
        ball: The ball object
        paddle: The paddle object

    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(paddle.rect)


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.

    Args:
        ball: The ball object
        brick: The brick object

    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(brick.rect) and not brick.is_destroyed()


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision response between ball and brick.

    Args:
        ball: The ball object
        brick: The brick object
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Simple bounce logic - reverse both directions
    ball.bounce(horizontal=True, vertical=True)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.

    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Calculate collision side
    if ball.rect.bottom >= paddle.rect.top and ball.rect.top <= paddle.rect.bottom:
        # Vertical collision
        if ball.rect.right >= paddle.rect.left and ball.rect.left <= paddle.rect.right:
            # Reverse vertical direction
            ball.bounce(vertical=True)
            
            # Adjust horizontal speed based on where ball hits paddle
            relative_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.width / 2)
            ball.speed[0] = -relative_x * abs(ball.speed[0])


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Handle collisions with screen walls.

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
    
    # Bottom wall collision (game over condition)
    if ball.rect.bottom >= screen_height:
        ball.reset(screen_width // 2, screen_height // 2)
"""Collision detection and response logic for the brick breaker game."""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get paddle bounds
    paddle_left, paddle_top, paddle_right, paddle_bottom = paddle.get_bounds()
    
    # Check for collision
    return (
        ball_left < paddle_right and
        ball_right > paddle_left and
        ball_top < paddle_bottom and
        ball_bottom > paddle_top
    )


def check_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Check if the ball collides with a brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        True if there is a collision, False otherwise.
    """
    # Skip collision check if brick is destroyed
    if brick.is_destroyed:
        return False
        
    # Get ball bounds
    ball_left = ball.x - ball.radius
    ball_right = ball.x + ball.radius
    ball_top = ball.y - ball.radius
    ball_bottom = ball.y + ball.radius
    
    # Get brick bounds
    brick_left, brick_top, brick_right, brick_bottom = brick.get_bounds()
    
    # Check for collision
    return (
        ball_left < brick_right and
        ball_right > brick_left and
        ball_top < brick_bottom and
        ball_bottom > brick_top
    )


def handle_wall_collision(ball: Ball, screen_width: float, screen_height: float) -> None:
    """Handle collisions with screen walls.
    
    Args:
        ball: The ball object.
        screen_width: Width of the game screen.
        screen_height: Height of the game screen.
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce(vertical=True)


def handle_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response with the paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_collision(ball, paddle):
        # Bounce vertically when hitting the paddle
        ball.bounce(vertical=True)
        
        # Add some horizontal movement based on where the ball hits the paddle
        # Calculate relative hit position (-1.0 to 1.0)
        paddle_center_x = paddle.x + paddle.width / 2
        ball_relative_x = (ball.x - paddle_center_x) / (paddle.width / 2)
        
        # Adjust ball's horizontal velocity based on hit position
        # Ensure we don't get zero horizontal velocity
        if ball.dx == 0:
            ball.dx = 3 if ball_relative_x >= 0 else -3
        else:
            # Scale the horizontal velocity based on hit position
            ball.dx = 3 * ball_relative_x


def handle_brick_collision(ball: Ball, brick: Brick) -> None:
    """Handle collision response with a brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
    """
    if check_brick_collision(ball, brick):
        # Mark brick as destroyed
        brick.destroy()
        
        # Bounce the ball (simple bounce in both directions)
        ball.bounce(horizontal=True, vertical=True)
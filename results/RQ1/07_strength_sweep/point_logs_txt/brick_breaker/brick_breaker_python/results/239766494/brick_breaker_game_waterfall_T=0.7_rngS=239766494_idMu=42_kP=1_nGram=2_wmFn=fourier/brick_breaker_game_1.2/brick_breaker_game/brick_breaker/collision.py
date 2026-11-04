"""Collision detection and response rules for the brick breaker game."""

import pygame


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle.
        rect2: Second rectangle.
        
    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object.
        brick: The brick object.
        
    Returns:
        True if collision occurred and brick was destroyed, False otherwise.
    """
    if check_collision(ball.rect, brick.rect):
        brick.destroy()
        return True
    return False


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object.
        paddle: The paddle object.
    """
    if check_collision(ball.rect, paddle.rect):
        # Bounce the ball vertically when hitting the paddle
        ball.bounce(vertical=True)


def handle_ball_wall_collision(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """Handle collision between ball and walls.
    
    Args:
        ball: The ball object.
        screen_width: Width of the screen.
        screen_height: Height of the screen.
    """
    # Bounce off left and right walls
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce(horizontal=True)
    
    # Bounce off top wall
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
    
    # Ball goes below the paddle (lose condition)
    if ball.y + ball.radius >= screen_height:
        # Reset ball position
        ball.x = screen_width // 2
        ball.y = screen_height // 2
        # Reset velocity
        ball.dx = 5
        ball.dy = -5
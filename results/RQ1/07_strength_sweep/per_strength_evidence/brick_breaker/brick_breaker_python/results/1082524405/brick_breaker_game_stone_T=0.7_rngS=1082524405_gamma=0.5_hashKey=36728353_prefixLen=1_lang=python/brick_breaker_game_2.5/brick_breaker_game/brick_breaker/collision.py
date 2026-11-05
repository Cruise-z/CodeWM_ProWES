"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Tuple, Union


def check_collision(rect1: Tuple[float, float, float, float],
                    rect2: Tuple[float, float, float, float]) -> bool:
    """Check if two rectangles collide.

    Args:
        rect1: Tuple of (x, y, width, height) for the first rectangle.
        rect2: Tuple of (x, y, width, height) for the second rectangle.

    Returns:
        True if the rectangles overlap, False otherwise.
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2

    # Calculate the edges of the rectangles
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2

    # Check if rectangles overlap
    return not (right1 <= left2 or  # rect1 is to the left of rect2
                left1 >= right2 or   # rect1 is to the right of rect2
                bottom1 <= top2 or   # rect1 is above rect2
                top1 >= bottom2)     # rect1 is below rect2


def resolve_ball_paddle_collision(ball_rect: pygame.Rect,
                                  paddle_rect: pygame.Rect) -> Tuple[bool, bool]:
    """Resolve collision between ball and paddle.

    Args:
        ball_rect: Rectangle representing the ball's position and size.
        paddle_rect: Rectangle representing the paddle's position and size.

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions
        the ball should bounce.
    """
    # Check if ball is colliding with paddle
    if not ball_rect.colliderect(paddle_rect):
        return False, False

    # Determine collision side
    # Calculate center positions
    ball_center_x = ball_rect.centerx
    paddle_center_x = paddle_rect.centerx

    # Calculate overlap amounts
    left_overlap = ball_rect.right - paddle_rect.left
    right_overlap = paddle_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - paddle_rect.top
    bottom_overlap = paddle_rect.bottom - ball_rect.top

    # Find minimum overlap to determine collision direction
    min_horizontal = min(left_overlap, right_overlap)
    min_vertical = min(top_overlap, bottom_overlap)

    # Horizontal collision
    if min_horizontal < min_vertical:
        # Ball hit paddle from left or right
        if ball_center_x < paddle_center_x:
            # Ball came from the left
            return True, False
        else:
            # Ball came from the right
            return True, False
    else:
        # Vertical collision (ball hit top or bottom)
        if ball_rect.centery < paddle_rect.centery:
            # Ball came from above
            return False, True
        else:
            # Ball came from below
            return False, True


def resolve_ball_brick_collision(ball_rect: pygame.Rect,
                                 brick_rect: pygame.Rect) -> Tuple[bool, bool]:
    """Resolve collision between ball and brick.

    Args:
        ball_rect: Rectangle representing the ball's position and size.
        brick_rect: Rectangle representing the brick's position and size.

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions
        the ball should bounce.
    """
    # Check if ball is colliding with brick
    if not ball_rect.colliderect(brick_rect):
        return False, False

    # Calculate overlap amounts
    left_overlap = ball_rect.right - brick_rect.left
    right_overlap = brick_rect.right - ball_rect.left
    top_overlap = ball_rect.bottom - brick_rect.top
    bottom_overlap = brick_rect.bottom - ball_rect.top

    # Find minimum overlap to determine collision direction
    min_horizontal = min(left_overlap, right_overlap)
    min_vertical = min(top_overlap, bottom_overlap)

    # Horizontal collision
    if min_horizontal < min_vertical:
        return True, False
    else:
        return False, True


def resolve_wall_collision(ball_rect: pygame.Rect,
                           screen_width: float,
                           screen_height: float) -> Tuple[bool, bool]:
    """Resolve collision between ball and walls.

    Args:
        ball_rect: Rectangle representing the ball's position and size.
        screen_width: Width of the screen.
        screen_height: Height of the screen.

    Returns:
        Tuple of (horizontal_bounce, vertical_bounce) indicating which directions
        the ball should bounce.
    """
    horizontal_bounce = False
    vertical_bounce = False

    # Check left and right walls
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        horizontal_bounce = True

    # Check top wall
    if ball_rect.top <= 0:
        vertical_bounce = True

    # Check bottom wall (lose condition)
    if ball_rect.bottom >= screen_height:
        vertical_bounce = True

    return horizontal_bounce, vertical_bounce
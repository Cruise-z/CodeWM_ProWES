"""Ball entity for the brick breaker game."""

import pygame


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """Initialize the ball with position and velocity.
        
        Args:
            x: Initial x coordinate of the ball.
            y: Initial y coordinate of the ball.
            dx: Horizontal velocity of the ball.
            dy: Vertical velocity of the ball.
        """
        self.x = x
        self.y = y
        self.dx = dx
        self.dy = dy
        self.radius = 10
        self.rect = pygame.Rect(x - self.radius, y - self.radius,
                                self.radius * 2, self.radius * 2)

    def move(self) -> None:
        """Move the ball according to its velocity."""
        self.x += self.dx
        self.y += self.dy
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal: If True, reverse horizontal velocity.
            vertical: If True, reverse vertical velocity.
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy
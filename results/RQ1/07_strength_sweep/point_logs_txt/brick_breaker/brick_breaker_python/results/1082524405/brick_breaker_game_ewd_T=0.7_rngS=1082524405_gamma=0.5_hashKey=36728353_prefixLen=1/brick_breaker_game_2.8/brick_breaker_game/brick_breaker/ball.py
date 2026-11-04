"""Ball entity for the brick breaker game."""

from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """Initialize the ball with position and velocity.
        
        Args:
            x: Initial x-coordinate of the ball.
            y: Initial y-coordinate of the ball.
            dx: Horizontal velocity of the ball.
            dy: Vertical velocity of the ball.
        """
        self._x = x
        self._y = y
        self._dx = dx
        self._dy = dy
        self._radius = 10

    @property
    def x(self) -> float:
        """Get the x-coordinate of the ball."""
        return self._x

    @property
    def y(self) -> float:
        """Get the y-coordinate of the ball."""
        return self._y

    @property
    def radius(self) -> int:
        """Get the radius of the ball."""
        return self._radius

    def move(self) -> None:
        """Move the ball based on its velocity."""
        self._x += self._dx
        self._y += self._dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal: If True, reverse horizontal velocity.
            vertical: If True, reverse vertical velocity.
        """
        if horizontal:
            self._dx = -self._dx
        if vertical:
            self._dy = -self._dy
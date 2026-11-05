"""Paddle entity for the brick breaker game."""

from typing import Optional


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 15.0):
        """Initialize the paddle with position and dimensions.

        Args:
            x: Initial x coordinate of the paddle
            y: Initial y coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.velocity_x = 0.0

    def move(self, screen_width: float, paddle_speed: float = 5.0) -> None:
        """Move the paddle horizontally within screen bounds.

        Args:
            screen_width: Width of the game screen
            paddle_speed: Speed at which the paddle moves
        """
        # Update position based on velocity
        self.x += self.velocity_x * paddle_speed
        
        # Keep paddle within screen bounds
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width

    def get_position(self) -> tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            A tuple containing (x, y) coordinates of the paddle top-left corner
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the paddle.

        Args:
            x: New x coordinate of the paddle top-left corner
            y: New y coordinate of the paddle top-left corner
        """
        self.x = x
        self.y = y

    def set_velocity(self, velocity_x: float) -> None:
        """Set the horizontal velocity of the paddle.

        Args:
            velocity_x: New horizontal velocity
        """
        self.velocity_x = velocity_x

    def get_velocity(self) -> float:
        """Get the current horizontal velocity of the paddle.

        Returns:
            Current horizontal velocity
        """
        return self.velocity_x

    def get_bounds(self) -> tuple[float, float, float, float]:
        """Get the bounding box coordinates of the paddle.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset the paddle to a new position with zero velocity.

        Args:
            x: New x coordinate of the paddle top-left corner
            y: New y coordinate of the paddle top-left corner
        """
        self.set_position(x, y)
        self.set_velocity(0.0)
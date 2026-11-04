"""Tank entity module for the tank battle game."""

from typing import Tuple


class Tank:
    """Represents a tank entity in the game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the tank with a starting position.

        Args:
            position: The initial position of the tank as (x, y) coordinates.
                      Defaults to (0.0, 0.0).
        """
        self._position = position

    def move(self, direction: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Move the tank in the specified direction.

        Args:
            direction: The direction vector (dx, dy) to move the tank.
                       Defaults to (0.0, 0.0) which means no movement.
        """
        self._position = (
            self._position[0] + direction[0],
            self._position[1] + direction[1]
        )

    def fire(self) -> Tuple[float, float]:
        """Fire a projectile from the tank.

        Returns:
            The position from where the projectile was fired.
        """
        # In a more complex implementation, this might create a projectile object
        # For now, we just return the current tank position
        return self._position

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the tank.

        Returns:
            The current position as (x, y) coordinates.
        """
        return self._position
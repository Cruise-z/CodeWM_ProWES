"""Game state management module for the tank battle game."""

from typing import Tuple


class State:
    """Manages the game state including tracking game over conditions."""

    def __init__(self, max_iterations: int = 1000) -> None:
        """Initialize the game state manager.

        Args:
            max_iterations: The maximum number of iterations before game over.
                           Defaults to 1000.
        """
        self._max_iterations = max_iterations
        self._current_iteration = 0
        self._game_over = False

    def initialize(self) -> None:
        """Initialize the game state."""
        self._current_iteration = 0
        self._game_over = False

    def update(
        self, 
        tank_position: Tuple[float, float], 
        projectile_position: Tuple[float, float]
    ) -> None:
        """Update the game state based on current positions.

        Args:
            tank_position: The current position of the tank as (x, y) coordinates.
            projectile_position: The current position of the projectile as (x, y) coordinates.
        """
        self._current_iteration += 1
        
        # Check if maximum iterations reached
        if self._current_iteration >= self._max_iterations:
            self._game_over = True

    def is_game_over(self) -> bool:
        """Check if the game is over.

        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
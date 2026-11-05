"""Game state management module for the tank battle game."""

from typing import Tuple


class State:
    """Manages the game state including initialization, updates, and game over conditions."""

    def __init__(self, game_over: bool = False) -> None:
        """Initialize the game state.

        Args:
            game_over: Indicates if the game is currently over. Defaults to False.
        """
        self._game_over = game_over

    def initialize(self) -> None:
        """Initialize the game state at the start of a new game."""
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
        # In a more complex implementation, this might update scores,
        # check win/lose conditions, or trigger events
        # For now, it's a placeholder that could be extended
        pass

    def is_game_over(self) -> bool:
        """Check if the game is over.

        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over

    def set_game_over(self, game_over: bool) -> None:
        """Set the game over state.

        Args:
            game_over: True to end the game, False to continue.
        """
        self._game_over = game_over
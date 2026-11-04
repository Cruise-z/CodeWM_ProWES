"""Game state management module for the tank battle game."""

from typing import Tuple


class State:
    """Manages the game state including initialization, updates, and game over conditions."""

    def __init__(self) -> None:
        """Initialize the game state."""
        self._is_game_over = False
        self._score = 0
        self._tank_position = (0.0, 0.0)
        self._projectile_position = (0.0, 0.0)

    def initialize(self) -> None:
        """Initialize the game state at the beginning of a new game."""
        self._is_game_over = False
        self._score = 0
        self._tank_position = (0.0, 0.0)
        self._projectile_position = (0.0, 0.0)

    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._is_game_over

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
        self._tank_position = tank_position
        self._projectile_position = projectile_position
        
        # Example game over condition: if projectile is at a certain position
        # This is a placeholder - in a real implementation, this could be more complex
        if self._projectile_position[0] > 100.0:  # Example threshold
            self._is_game_over = True
            
        # Example score update
        self._score += 1

    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current game score.
        """
        return self._score

    def get_tank_position(self) -> Tuple[float, float]:
        """Get the current tank position.
        
        Returns:
            The current tank position as (x, y) coordinates.
        """
        return self._tank_position

    def get_projectile_position(self) -> Tuple[float, float]:
        """Get the current projectile position.
        
        Returns:
            The current projectile position as (x, y) coordinates.
        """
        return self._projectile_position
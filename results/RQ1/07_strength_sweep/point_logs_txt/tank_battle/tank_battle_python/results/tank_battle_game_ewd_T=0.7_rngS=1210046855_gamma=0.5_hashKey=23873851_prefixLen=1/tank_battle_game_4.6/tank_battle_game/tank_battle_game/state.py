"""Game state update module for the tank battle game."""

from typing import Optional


class State:
    """Manages the game state updates.
    
    This class implements the logic for updating the overall game state
    based on events like collisions, projectile movements, and tank actions.
    """

    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._score = 0
        self._game_over = False

    def update(self) -> None:
        """Update the game state.
        
        This method would contain logic to update various game state elements
        such as score, game over conditions, or other dynamic properties.
        """
        # Placeholder implementation for state updates
        # In a full implementation, this might update scores, check win/lose conditions,
        # or manage other game state variables
        pass

    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            int: The current game score.
        """
        return self._score

    def set_score(self, score: int) -> None:
        """Set the game score.
        
        Args:
            score: The new score to set.
        """
        self._score = score

    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over

    def set_game_over(self, game_over: bool) -> None:
        """Set the game over status.
        
        Args:
            game_over: True to mark game as over, False otherwise.
        """
        self._game_over = game_over
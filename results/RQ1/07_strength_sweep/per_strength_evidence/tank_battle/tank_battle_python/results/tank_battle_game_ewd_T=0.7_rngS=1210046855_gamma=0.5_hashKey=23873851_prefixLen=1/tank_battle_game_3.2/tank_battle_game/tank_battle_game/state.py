"""Game state management module for the tank battle game."""

from typing import Optional


class State:
    """Manages the game state updates and tracking."""
    
    def __init__(self) -> None:
        """Initialize the game state."""
        self._current_state: Optional[str] = None
    
    def update(self, new_state: str) -> None:
        """Update the current game state.
        
        Args:
            new_state: The new state to set.
        """
        self._current_state = new_state
    
    def get(self) -> Optional[str]:
        """Get the current game state.
        
        Returns:
            The current game state, or None if not initialized.
        """
        return self._current_state
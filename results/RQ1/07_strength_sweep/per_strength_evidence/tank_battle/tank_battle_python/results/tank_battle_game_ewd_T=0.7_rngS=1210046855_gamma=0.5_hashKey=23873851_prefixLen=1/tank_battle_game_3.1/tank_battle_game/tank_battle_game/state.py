"""Game state management module for the tank battle game."""

class State:
    """Manages the game state including lifecycle and win/lose conditions."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._current_state: str = "idle"
        self._game_over: bool = False
    
    def update(self, new_state: str) -> None:
        """Update the current game state.
        
        Args:
            new_state (str): The new state to set.
        """
        self._current_state = new_state
        # Simple game over condition for demonstration
        if new_state == "game_over":
            self._game_over = True
    
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over
    
    def get_current_state(self) -> str:
        """Get the current game state.
        
        Returns:
            str: Current game state.
        """
        return self._current_state
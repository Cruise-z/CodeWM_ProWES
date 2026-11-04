"""Game state management module for the tank battle game."""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, health, and game status."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "game_over": False,
            "round_number": 1
        }
    
    def update(self) -> None:
        """Update the game state based on current game conditions.
        
        This method would typically be called each frame or game cycle to
        synchronize the game state with the current game situation.
        """
        # Example state update logic
        # In a real implementation, this would contain more complex state management
        # such as updating scores, health, checking win/lose conditions, etc.
        if self._game_data["health"] <= 0:
            self._game_data["game_over"] = True
        
        # Placeholder for actual state update logic
        # This could include:
        # - Updating player scores
        # - Managing round transitions
        # - Handling game end conditions
        print("Game state updated")
    
    def get_data(self) -> Dict[str, Any]:
        """Retrieve the current game state data.
        
        Returns:
            Dict[str, Any]: Current game state information.
        """
        return self._game_data.copy()
    
    def set_data(self, key: str, value: Any) -> None:
        """Set a specific piece of game state data.
        
        Args:
            key: The state key to update.
            value: The new value for the state key.
        """
        self._game_data[key] = value
"""Game state management module for the tank battle game."""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_over: bool = False
        self._score: int = 0
        self._level: int = 1
    
    def update(self, event: Optional[str]) -> None:
        """Update the game state based on the provided event.
        
        Args:
            event: An optional string representing a game event.
                   Currently unused but allows for future extensibility.
        """
        # In a more complex implementation, this method would process
        # different types of events and update the game state accordingly
        # For now, we'll just handle basic state updates
        
        # Example logic for updating score (would be more sophisticated in reality)
        if event == "hit_target":
            self._score += 100
        elif event == "level_complete":
            self._level += 1
        elif event == "game_over":
            self._game_over = True
        
        # Default behavior - increment score slightly for each update
        # This is a placeholder for more meaningful game state logic
        self._score += 1
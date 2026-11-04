"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state."""

    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically handle state transitions,
        score updates, round management, and game end conditions.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like hits, misses, scoring, etc.
        # For now, we'll just print a message to indicate state update
        print(f"Updating game state: {self._game_data}")
        
        # Example of updating game data
        self._game_data["score"] += 10
        self._game_data["round"] += 1
        
        # Check for game over condition (example)
        if self._game_data["round"] > 10:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"

    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            Dictionary containing current game state information
        """
        return self._game_data.copy()
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
        """
        return self._game_data["score"]
        
    @property
    def round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._game_data["round"]
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_data["game_over"]
        
    @property
    def winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            Name of the winner or None if no winner yet
        """
        return self._game_data["winner"]
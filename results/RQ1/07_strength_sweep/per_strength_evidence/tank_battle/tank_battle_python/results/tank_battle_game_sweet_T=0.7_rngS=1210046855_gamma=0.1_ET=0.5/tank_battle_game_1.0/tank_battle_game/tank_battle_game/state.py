"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any


class State:
    """Handles updating and managing the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score, round number,
        and other relevant game information.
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
        
        This method would typically handle state transitions, score updates,
        and other game logic that needs to be processed each frame or event.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on collisions, player actions, etc.
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game data dictionary.
        
        Returns:
            A dictionary containing current game state information.
        """
        return self._game_data
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score as an integer.
        """
        return self._game_data["score"]
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by specified points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_data["score"] += points
    
    def set_game_over(self, winner: str = None) -> None:
        """
        Set the game as over with an optional winner.
        
        Args:
            winner: Optional name of the winning player/team.
        """
        self._game_data["game_over"] = True
        self._game_data["winner"] = winner
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their defaults.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
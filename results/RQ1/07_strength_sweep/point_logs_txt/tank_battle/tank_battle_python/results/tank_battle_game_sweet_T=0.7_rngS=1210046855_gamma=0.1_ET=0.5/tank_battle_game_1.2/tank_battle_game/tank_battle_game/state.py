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
        Update the game state based on recent events.
        
        This method would typically process game events, update scores,
        check win/lose conditions, and manage game progression.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on various events and interactions
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game data.
        
        Returns:
            A dictionary containing current game state information.
        """
        return self._game_data
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score of the game.
        """
        return self._game_data["score"]
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_data["score"] += points
    
    def set_game_over(self, winner: str = None) -> None:
        """
        Set the game over state.
        
        Args:
            winner: Optional name of the winning player/team.
        """
        self._game_data["game_over"] = True
        self._game_data["winner"] = winner
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method clears the current game state and resets it to defaults.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
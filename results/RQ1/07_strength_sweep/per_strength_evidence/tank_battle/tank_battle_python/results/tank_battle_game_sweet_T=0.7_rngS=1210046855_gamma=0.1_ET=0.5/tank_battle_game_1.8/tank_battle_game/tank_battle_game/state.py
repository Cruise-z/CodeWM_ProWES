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
        # the game state based on recent events
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state information.
        """
        return self._game_data.copy()
    
    def set_state(self, data: Dict[str, Any]) -> None:
        """
        Set the game state with provided data.
        
        Args:
            data: A dictionary containing game state information to update.
        """
        self._game_data.update(data)
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score of the game.
        """
        return self._game_data.get("score", 0)
    
    @score.setter
    def score(self, value: int) -> None:
        """
        Set the game score.
        
        Args:
            value: The new score value to set.
        """
        self._game_data["score"] = value
    
    @property
    def round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._game_data.get("round", 1)
    
    @round.setter
    def round(self, value: int) -> None:
        """
        Set the current round number.
        
        Args:
            value: The new round number to set.
        """
        self._game_data["round"] = value
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data.get("game_over", False)
    
    @game_over.setter
    def game_over(self, value: bool) -> None:
        """
        Set the game over status.
        
        Args:
            value: The new game over status to set.
        """
        self._game_data["game_over"] = value
    
    @property
    def winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            The name or identifier of the winning player/team.
        """
        return self._game_data.get("winner", None)
    
    @winner.setter
    def winner(self, value: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            value: The name or identifier of the winning player/team.
        """
        self._game_data["winner"] = value
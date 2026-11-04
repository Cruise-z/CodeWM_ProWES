"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any


class State:
    """Handles updating and managing the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including scores, round information,
        and any other relevant game data.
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
        round management, and other game logic that affects the overall state.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on various factors like collisions, scoring, etc.
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            A dictionary containing all current game state information.
        """
        return self._game_data
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score of the game.
        """
        return self._game_data["score"]
    
    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score: The new score to set.
        """
        self._game_data["score"] = score
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._game_data["round"]
    
    def set_round(self, round_num: int) -> None:
        """
        Set the current round number.
        
        Args:
            round_num: The new round number to set.
        """
        self._game_data["round"] = round_num
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data["game_over"]
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True to mark game as over, False otherwise.
        """
        self._game_data["game_over"] = game_over
    
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            The name or identifier of the winning player/team.
        """
        return self._game_data["winner"]
    
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: The name or identifier of the winning player/team.
        """
        self._game_data["winner"] = winner
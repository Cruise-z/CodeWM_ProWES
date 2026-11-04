"""
Game state update module for the tank battle game.

This module implements the game state management logic, handling updates
to the overall game state based on events and actions.
"""

from typing import Dict, Any


class State:
    """
    Game state management class for tracking and updating game conditions.
    
    This class encapsulates the game's state, including scores, round information,
    and other game-related data that changes throughout gameplay.
    """

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score, round number,
        and other relevant game data.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method processes any changes to the game state that occur during
        a game tick, such as score updates, round progression, or game end conditions.
        """
        # In a real implementation, this would contain logic to update game state
        # For now, we'll just increment the round number
        self._game_data["round"] += 1
        
        # Example of potential state update logic:
        # if self._check_win_condition():
        #     self._game_data["game_over"] = True
        #     self._game_data["winner"] = self._determine_winner()

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            A dictionary containing all current game state information.
        """
        return self._game_data.copy()
        
    def set_score(self, score: int) -> None:
        """
        Set the current game score.
        
        Args:
            score: The new score to set.
        """
        self._game_data["score"] = score
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current game score.
        """
        return self._game_data["score"]
        
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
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
        
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._game_data["round"]
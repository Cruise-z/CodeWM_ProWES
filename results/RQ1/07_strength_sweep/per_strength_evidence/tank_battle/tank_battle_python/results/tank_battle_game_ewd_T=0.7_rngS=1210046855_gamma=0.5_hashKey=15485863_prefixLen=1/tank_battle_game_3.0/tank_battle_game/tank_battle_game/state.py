"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class provides methods to update and manage the overall game state
    including scores, round information, and game status.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state management system.
        
        Sets up default game state values including scores, rounds, and status.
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
        
        This method should be called regularly during the game loop to
        synchronize game state changes such as score updates, round progression,
        and game ending conditions.
        """
        # Example state update logic
        # In a real implementation, this would contain actual game state
        # update logic based on game events and conditions
        
        # Increment score (example logic)
        self._game_data["score"] += 10
        
        # Check win/lose conditions (example logic)
        if self._game_data["score"] >= 100:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
            
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current game score
        """
        return self._game_data["score"]
        
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._game_data["round"]
        
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_data["game_over"]
        
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: Name of the winning player/team, or None if no winner
        """
        return self._game_data["winner"]
        
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game data and resets to default starting conditions.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
        
    def get_all_data(self) -> Dict[str, Any]:
        """
        Get all game state data as a dictionary.
        
        Returns:
            Dict[str, Any]: Complete game state data
        """
        return self._game_data.copy()
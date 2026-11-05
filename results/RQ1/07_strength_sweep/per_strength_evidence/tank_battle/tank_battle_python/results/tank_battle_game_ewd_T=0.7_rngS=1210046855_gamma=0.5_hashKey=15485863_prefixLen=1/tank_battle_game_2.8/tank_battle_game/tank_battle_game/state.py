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
        
        Sets up default game state values including scores, round count,
        and game status flags.
        """
        self._game_over: bool = False
        self._round_number: int = 1
        self._scores: Dict[str, int] = {
            "player": 0,
            "enemy": 0
        }
        self._game_status: str = "playing"
        
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method should be called regularly during the game loop to
        handle state transitions, score updates, and game progression.
        """
        # In a more complex implementation, this would contain logic
        # for updating scores, checking win/lose conditions, etc.
        pass
        
    def increment_round(self) -> None:
        """
        Increment the current round number.
        """
        self._round_number += 1
        
    def set_game_over(self, over: bool = True) -> None:
        """
        Set the game over status.
        
        Args:
            over: Boolean indicating if the game is over (default: True)
        """
        self._game_over = over
        
    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player: Player identifier ("player" or "enemy")
            points: Points to add to the player's score
        """
        if player in self._scores:
            self._scores[player] += points
            
    def get_score(self, player: str) -> int:
        """
        Get a player's current score.
        
        Args:
            player: Player identifier ("player" or "enemy")
            
        Returns:
            int: Current score for the specified player
        """
        return self._scores.get(player, 0)
        
    def reset_scores(self) -> None:
        """
        Reset all player scores to zero.
        """
        self._scores = {"player": 0, "enemy": 0}
        
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        return self._game_over
        
    def get_game_status(self) -> str:
        """
        Get the current game status.
        
        Returns:
            str: Current game status string
        """
        return self._game_status
        
    def set_game_status(self, status: str) -> None:
        """
        Set the current game status.
        
        Args:
            status: New game status string
        """
        self._game_status = status
        
    def get_state_dict(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dict[str, Any]: Dictionary containing current game state data
        """
        return {
            "game_over": self._game_over,
            "round_number": self._round_number,
            "scores": self._scores.copy(),
            "game_status": self._game_status
        }
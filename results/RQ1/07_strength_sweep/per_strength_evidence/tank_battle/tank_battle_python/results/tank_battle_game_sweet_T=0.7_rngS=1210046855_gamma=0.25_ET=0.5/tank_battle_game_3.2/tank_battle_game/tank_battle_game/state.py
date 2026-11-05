"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state.
    
    This class handles the tracking and updating of various game state variables
    such as scores, player health, round information, and game status.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game with default parameters.
        """
        self._game_status = "playing"  # Can be "playing", "paused", "ended"
        self._scores: Dict[str, int] = {"player": 0, "enemy": 0}
        self._round_number = 1
        self._game_time = 0.0
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs necessary updates to the game state such as
        incrementing game time, checking win/lose conditions, and updating
        scores based on recent events.
        """
        # Increment game time
        self._game_time += 1.0
        
        # In a more complex implementation, this would:
        # - Check win/lose conditions
        # - Update scores based on recent events
        # - Manage round transitions
        # - Handle game over scenarios
        
        # For now, we'll just simulate a basic state update
        if self._game_time > 100.0:
            self._game_status = "ended"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            A dictionary containing all current game state variables.
        """
        return {
            "game_status": self._game_status,
            "scores": self._scores.copy(),  # Return a copy to prevent external modification
            "round_number": self._round_number,
            "game_time": self._game_time
        }
    
    def set_score(self, player: str, score: int) -> None:
        """
        Set the score for a specific player.
        
        Args:
            player: The player identifier ("player" or "enemy").
            score: The new score value for the player.
        """
        if player in self._scores:
            self._scores[player] = score
    
    def get_score(self, player: str) -> int:
        """
        Get the score for a specific player.
        
        Args:
            player: The player identifier ("player" or "enemy").
            
        Returns:
            The current score for the specified player.
        """
        return self._scores.get(player, 0)
    
    def increment_round(self) -> None:
        """
        Increment the current round number.
        """
        self._round_number += 1
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._round_number
    
    def get_game_time(self) -> float:
        """
        Get the current game time.
        
        Returns:
            The elapsed game time.
        """
        return self._game_time
    
    def end_game(self) -> None:
        """
        End the current game.
        """
        self._game_status = "ended"
    
    def pause_game(self) -> None:
        """
        Pause the current game.
        """
        self._game_status = "paused"
    
    def resume_game(self) -> None:
        """
        Resume the paused game.
        """
        self._game_status = "playing"
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_status == "ended"
    
    def is_paused(self) -> bool:
        """
        Check if the game is currently paused.
        
        Returns:
            True if the game is paused, False otherwise.
        """
        return self._game_status == "paused"
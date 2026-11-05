"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles the tracking and updating of game state information
    such as scores, game status, and other relevant data.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_running = True
        self._scores = {"player": 0, "enemy": 0}
        self._round_number = 1
        self._game_over = False
        
    def update(self) -> None:
        """
        Update the game state.
        
        This method should be called each frame to handle game state updates
        such as score tracking, round progression, and game end conditions.
        """
        # In a more complex implementation, this might:
        # - Check for win/lose conditions
        # - Update scores
        # - Manage round transitions
        # - Handle game over states
        
        # For now, we'll just ensure the game continues running
        pass
        
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state information
        """
        return {
            "game_running": self._game_running,
            "scores": self._scores.copy(),  # Return a copy to prevent external modification
            "round_number": self._round_number,
            "game_over": self._game_over
        }
        
    def set_game_running(self, running: bool) -> None:
        """
        Set whether the game is currently running.
        
        Args:
            running: True if game should continue running, False otherwise
        """
        self._game_running = running
        
    def get_game_running(self) -> bool:
        """
        Get whether the game is currently running.
        
        Returns:
            True if game is running, False otherwise
        """
        return self._game_running
        
    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player: Player identifier ("player" or "enemy")
            points: Number of points to add
        """
        if player in self._scores:
            self._scores[player] += points
            
    def get_scores(self) -> Dict[str, int]:
        """
        Get the current scores for all players.
        
        Returns:
            Dictionary containing player scores
        """
        return self._scores.copy()
        
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1
        
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._round_number
        
    def set_game_over(self, over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            over: True if game is over, False otherwise
        """
        self._game_over = over
        
    def get_game_over(self) -> bool:
        """
        Get whether the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
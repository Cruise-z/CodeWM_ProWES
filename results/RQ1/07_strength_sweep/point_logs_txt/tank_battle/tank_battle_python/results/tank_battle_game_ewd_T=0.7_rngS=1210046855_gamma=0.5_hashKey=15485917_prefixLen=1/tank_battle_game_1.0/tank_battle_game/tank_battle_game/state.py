"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state.
    
    This class handles the tracking and updating of various game state variables
    such as scores, round information, and game status.
    """

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        """
        self._game_running = False
        self._round_number = 1
        self._scores: Dict[str, int] = {"player": 0, "enemy": 0}
        self._game_over = False

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically handle state transitions, score updates,
        and other game logic that needs to be processed each frame or tick.
        """
        # In a more complex implementation, this might check for win/lose conditions
        # or update scores based on recent events
        
        # For now, we'll just ensure the game is running
        if not self._game_over:
            self._game_running = True

    def get_game_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information.
        """
        return {
            "game_running": self._game_running,
            "round_number": self._round_number,
            "scores": self._scores.copy(),  # Return a copy to prevent external modification
            "game_over": self._game_over
        }

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over flag.
        
        Args:
            game_over (bool): True if the game should be marked as over, False otherwise.
        """
        self._game_over = game_over

    def increment_round(self) -> None:
        """
        Increment the current round number.
        """
        self._round_number += 1

    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player (str): The player identifier ('player' or 'enemy').
            points (int): The number of points to add.
        """
        if player in self._scores:
            self._scores[player] += points

    def reset_scores(self) -> None:
        """
        Reset all player scores to zero.
        """
        self._scores = {"player": 0, "enemy": 0}

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over

    def is_game_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            bool: True if the game is running, False otherwise.
        """
        return self._game_running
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
        handle state transitions and updates.
        """
        # Example state update logic
        # In a real implementation, this would include:
        # - Checking win/lose conditions
        # - Updating scores
        # - Managing round transitions
        # - Updating game status
        
        # For now, we'll just simulate a basic state update
        pass
        
    def end_game(self) -> None:
        """
        End the current game session.
        
        Sets the game over flag and updates the game status.
        """
        self._game_over = True
        self._game_status = "game_over"
        
    def next_round(self) -> None:
        """
        Advance to the next round.
        
        Increments the round number and resets relevant state variables.
        """
        self._round_number += 1
        
    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player: Player identifier ("player" or "enemy")
            points: Points to add to the player's score
        """
        if player in self._scores:
            self._scores[player] += points
            
    def get_scores(self) -> Dict[str, int]:
        """
        Get current scores for all players.
        
        Returns:
            Dict[str, int]: Dictionary mapping player identifiers to their scores
        """
        return self._scores.copy()
        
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
            bool: True if game is over, False otherwise
        """
        return self._game_over
        
    def get_game_status(self) -> str:
        """
        Get the current game status.
        
        Returns:
            str: Current game status string
        """
        return self._game_status
        
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears scores, resets round number, and sets game status back to playing.
        """
        self._game_over = False
        self._round_number = 1
        self._scores = {"player": 0, "enemy": 0}
        self._game_status = "playing"
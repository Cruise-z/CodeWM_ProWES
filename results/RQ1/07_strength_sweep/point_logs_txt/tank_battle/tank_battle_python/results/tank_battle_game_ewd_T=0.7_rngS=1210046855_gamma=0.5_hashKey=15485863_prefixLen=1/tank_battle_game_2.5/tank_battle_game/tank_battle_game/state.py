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
        
        Sets up default game state values including scores, round number,
        and game status flags.
        """
        self._game_over = False
        self._round_number = 1
        self._scores: Dict[str, int] = {
            "player": 0,
            "enemy": 0
        }
        self._game_status = "playing"  # Can be "playing", "paused", "game_over"
        
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method performs necessary state updates such as checking
        win/lose conditions, updating scores, and managing game progression.
        """
        # In a more complex game, this would contain logic to:
        # - Check win/lose conditions
        # - Update scores
        # - Manage round transitions
        # - Handle game status changes
        
        # For now, we'll just ensure basic state consistency
        if self._game_over:
            self._game_status = "game_over"
        elif self._game_status != "game_over":
            self._game_status = "playing"
            
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing all relevant game state information.
        """
        return {
            "game_over": self._game_over,
            "round_number": self._round_number,
            "scores": self._scores.copy(),  # Return a copy to prevent external modification
            "game_status": self._game_status
        }
        
    def set_score(self, player: str, score: int) -> None:
        """
        Set the score for a specific player.
        
        Args:
            player: The player identifier ("player" or "enemy")
            score: The new score value
        """
        if player in self._scores:
            self._scores[player] = score
            
    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player: The player identifier ("player" or "enemy")
            points: Points to add to the player's score
        """
        if player in self._scores:
            self._scores[player] += points
            
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1
        
    def end_game(self) -> None:
        """
        End the current game.
        """
        self._game_over = True
        
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_over = False
        self._round_number = 1
        self._scores = {"player": 0, "enemy": 0}
        self._game_status = "playing"
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        return self._game_over
        
    @property
    def round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number
        
    @property
    def game_status(self) -> str:
        """
        Get the current game status.
        
        Returns:
            str: Current game status ("playing", "paused", "game_over")
        """
        return self._game_status
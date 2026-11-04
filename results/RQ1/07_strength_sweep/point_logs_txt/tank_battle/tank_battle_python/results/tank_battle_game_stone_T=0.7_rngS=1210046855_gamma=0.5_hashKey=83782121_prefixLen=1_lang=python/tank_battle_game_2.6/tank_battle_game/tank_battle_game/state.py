"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
and manages the overall game lifecycle.
"""

from typing import Optional


class State:
    """Manages the game state including initialization, updates, and finalization."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_over: bool = False
        self._score: int = 0
        self._round_number: int = 1
        
    def initialize(self) -> None:
        """Initialize the game state at the start of a new game.
        
        This method sets up the initial state of the game including score and round number.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1
        print("Game initialized")
        
    def update(self) -> None:
        """Update the game state after an event occurs.
        
        This method would typically increment score or update game statistics
        when certain events happen like a successful hit.
        """
        if not self._game_over:
            self._score += 10
            print(f"Score updated to {self._score}")
            
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        # For simplicity, we'll end the game after a few rounds
        # In a real implementation, this could check for win/lose conditions
        return self._game_over or self._round_number > 5
        
    def finalize(self) -> None:
        """Finalize the game state when the game ends.
        
        This method performs cleanup operations and displays final results.
        """
        self._game_over = True
        print(f"Game over! Final score: {self._score}")
        
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
        
    def get_round_number(self) -> int:
        """Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number
        
    def set_round_number(self, round_num: int) -> None:
        """Set the current round number.
        
        Args:
            round_num (int): The new round number.
        """
        self._round_number = round_num
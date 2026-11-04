"""
Game state update module for the tank battle game.

This module implements the game state management logic,
which is a pure rule implementation in the game domain.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class provides methods to update and manage the overall game state
    including scores, round information, and game progress tracking.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state management system.
        
        Sets up default game state values including score tracking,
        round counters, and game status indicators.
        """
        # Initialize game statistics
        self._score: int = 0
        self._round: int = 1
        self._game_over: bool = False
        self._winner: str = ""
        
        # Initialize game configuration
        self._max_rounds: int = 10
        self._winning_score: int = 100
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method performs necessary state transitions and updates
        including score adjustments, round progression, and game end conditions.
        """
        # For simplicity, we'll just print a message indicating state update
        # In a real implementation, this would contain actual game logic
        # such as updating scores, checking win conditions, etc.
        print("Updating game state...")
        
        # Example state update logic (simplified)
        self._score += 10  # Add points for some action
        
        # Check win condition
        if self._score >= self._winning_score:
            self._game_over = True
            self._winner = "Player"
        
        # Increment round if needed
        if self._round < self._max_rounds and self._game_over:
            self._round += 1
            self._game_over = False  # Reset for next round
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information.
        """
        return {
            "score": self._score,
            "round": self._round,
            "game_over": self._game_over,
            "winner": self._winner,
            "max_rounds": self._max_rounds,
            "winning_score": self._winning_score
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game statistics and configuration to their
        default values, preparing the game for a new session.
        """
        self._score = 0
        self._round = 1
        self._game_over = False
        self._winner = ""
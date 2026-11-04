"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, managing the game loop, and handling game states.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game components."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default or custom grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Game completion status message.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        try:
            # Initialize game state
            self._reset_game()
            
            # Simulate a few game steps
            self._simulate_game_steps()
            
            # Return success status
            return "Game completed successfully"
            
        except Exception as e:
            return f"Error occurred during game execution: {str(e)}"
    
    def _reset_game(self) -> None:
        """Reset the game state to initial conditions."""
        self._snake.reset()
        self._food.reset()
        self._game_over = False
    
    def _simulate_game_steps(self) -> None:
        """Simulate a few game steps for demonstration purposes."""
        # Move snake right
        self._snake.move((1, 0))
        
        # Check for collision with food
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
        
        # Check for wall collision
        if self._collision.check_wall_collision(self._snake):
            self._game_over = True
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
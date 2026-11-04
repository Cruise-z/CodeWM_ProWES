"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20).
            grid_height: Height of the game grid (default: 15).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision_detector = Collision(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        self._initialize_game()
        
        # Simulate one game tick
        self._update_game_state()
        
        if self._game_over:
            return "Game over"
        else:
            return "Game completed successfully"
            
    def _initialize_game(self) -> None:
        """Initialize game state."""
        self._game_over = False
        
    def _update_game_state(self) -> None:
        """Update the game state for one iteration."""
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision_detector.check_collision(
            self._snake, self._food
        )
        
        # Handle collision outcomes
        if collision_type == "boundary" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
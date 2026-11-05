"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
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
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # For this simple implementation, we'll simulate a single game step
        # In a full implementation, this would contain a proper game loop
        self._update_game_state()
        
        if self._game_over:
            return "Game over"
        else:
            return "Game completed successfully"
            
    def _update_game_state(self) -> None:
        """
        Update the game state for one iteration.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle collision results
        if collision_result == "boundary" or collision_result == "self":
            self._game_over = True
        elif collision_result == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
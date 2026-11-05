"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the game with a specified grid size.
        
        Args:
            grid_size: A tuple (width, height) representing the game grid dimensions.
                       Defaults to a 20x20 grid.
        """
        self._grid_width, self._grid_height = grid_size
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        self._score = 0

    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll just simulate a basic game flow
        self._initialize_game()
        
        # Simulate one game step
        self._update_game_state()
        
        # Check if game is over
        if self._game_over:
            return "Game Over"
        
        return None

    def _initialize_game(self) -> None:
        """Initialize the game state."""
        self._game_over = False
        self._score = 0
        # Reset snake and food positions
        self._snake = Snake()
        self._food = Food((self._grid_width, self._grid_height))

    def _update_game_state(self) -> None:
        """Update the game state for one frame."""
        # Move the snake
        self._snake.move((1, 0))  # Move right for demonstration
        
        # Check for collisions
        if self._collision.check_wall_collision(self._snake):
            self._game_over = True
            return
            
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 1
            self._food.generate_food()
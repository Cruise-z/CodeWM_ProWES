"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game logic and manages game state."""
    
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
        self._game_over = False
        self._score = 0
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String describing the result of the game execution.
        """
        # In a real implementation, this would contain the game loop
        # For now, we'll simulate a basic game flow
        try:
            # Simulate one game step
            self._update_game_state()
            return "Game completed successfully"
        except Exception as e:
            return f"Error occurred during game execution: {str(e)}"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        direction = (1, 0)  # Move right as default
        self._snake.move(direction)
        
        # Check for collisions
        head = self._snake.head
        wall_collision = Collision.check_wall_collision(
            head, self._grid_width, self._grid_height
        )
        snake_collision = Collision.check_snake_collision(
            head, self._snake.segments
        )
        
        if wall_collision or snake_collision:
            self._game_over = True
            return
        
        # Check if food was eaten
        if Collision.check_food_collision(head, self._food.position):
            self._snake.grow()
            self._score += 10
            self._food.reset(self._snake.segments)
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._snake.segments)
        self._game_over = False
        self._score = 0
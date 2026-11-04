"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game state."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default settings.
        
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
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # For this implementation, we'll simulate a simple game loop
        # In a real implementation, this would involve pygame event handling
        # and continuous updates
        
        # Simulate one game tick
        self._update_game_state()
        
        if self._game_over:
            return "Game over! Final score: " + str(self._score)
        else:
            return "Game completed successfully"
            
    def _update_game_state(self) -> None:
        """
        Update the game state for one tick.
        
        This method handles snake movement, collision checking,
        and food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake) or 
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
            return
            
        # Check if snake ate food
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
            
    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            dict: Dictionary containing current game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "game_over": self._game_over,
            "score": self._score
        }
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
            
        Returns:
            str: Status message indicating direction change result.
        """
        return self._snake.change_direction(direction)
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current game score.
        """
        return self._score
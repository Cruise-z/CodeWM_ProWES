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
    """Orchestrates the main game logic and flow."""
    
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
        self._score = 0
        self._game_over = False
    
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
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll just return success as the basic structure is in place
        return "success"
    
    def update(self) -> str:
        """
        Update the game state for one frame.
        
        Returns:
            str: Status message indicating the result of the update operation.
        """
        if self._game_over:
            return "game_over"
        
        # Move the snake
        move_result = self._snake.move()
        if move_result != "success":
            self._game_over = True
            return move_result
        
        # Check for collisions
        if Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        ):
            # Handle collision
            if self._snake.head == self._food.position:
                # Snake ate the food
                self._snake.grow()
                self._score += 10
                self._food.generate_food()
            else:
                # Snake collided with itself or boundary
                self._game_over = True
        
        return "success"
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
        
        Returns:
            str: Status message indicating the result of the direction change.
        """
        return self._snake.change_direction(direction)
    
    def reset_game(self) -> str:
        """
        Reset the game to its initial state.
        
        Returns:
            str: Status message indicating the result of the reset operation.
        """
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._score = 0
        self._game_over = False
        return "success"
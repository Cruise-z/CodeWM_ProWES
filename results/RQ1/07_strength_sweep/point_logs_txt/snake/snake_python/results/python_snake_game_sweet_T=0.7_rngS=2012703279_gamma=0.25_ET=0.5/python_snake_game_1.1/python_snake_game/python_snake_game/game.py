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
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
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
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the actual game loop
        # For now, we'll simulate a basic game flow
        try:
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            if self._collision.check_boundary_collision(self._snake):
                self._game_over = True
                return "game_over"
                
            if self._collision.check_self_collision(self._snake):
                self._game_over = True
                return "game_over"
            
            # Check if snake ate food
            if self._collision.check_collision(self._snake, self._food):
                # Grow the snake and generate new food
                self._snake.grow()
                self._food.generate_food()
                self._score += 1
                
            return "success"
            
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
        """
        self._snake.change_direction(direction)
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._collision = Collision(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0
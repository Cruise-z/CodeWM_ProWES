"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, including snake movement,
    food generation, collision detection, and game over conditions.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the game with a specified grid size.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
        """
        self._grid_size = grid_size
        self._snake = Snake()
        self._food = Food(grid_size)
        self._game_over = False
        self._score = 0
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
        """
        return self._score
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game status message or None if successful.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll just return None to indicate success
        return None
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption, and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if Collision.check_snake_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, self._grid_size):
            self._game_over = True
    
    def change_snake_direction(self, direction: str) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: String representing the new direction ('UP', 'DOWN', 'LEFT', 'RIGHT')
        """
        self._snake.change_direction(direction)
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake = Snake()
        self._food = Food(self._grid_size)
        self._game_over = False
        self._score = 0
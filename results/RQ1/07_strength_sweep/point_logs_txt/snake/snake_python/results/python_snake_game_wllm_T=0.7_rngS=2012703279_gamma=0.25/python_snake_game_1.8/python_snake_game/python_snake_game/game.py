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
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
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
        # Simple game loop for demonstration purposes
        # In a real implementation, this would involve pygame events and rendering
        try:
            # Move snake once
            self._snake.move()
            
            # Check for collisions
            if self._collision.check_wall_collision(self._snake):
                self._game_over = True
            elif self._collision.check_self_collision(self._snake):
                self._game_over = True
            elif self._collision.check_collision(self._snake, self._food):
                # Snake ate food
                self._snake.grow()
                self._food.generate_food()
                
            # Check if game is over
            if self._game_over:
                return "Game over! Snake collided with wall or itself."
                
            return "Game running..."
            
        except Exception as e:
            return f"Error occurred during game execution: {str(e)}"
            
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food instance.
        """
        return self._food
        
    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            Collision: The collision detector instance.
        """
        return self._collision
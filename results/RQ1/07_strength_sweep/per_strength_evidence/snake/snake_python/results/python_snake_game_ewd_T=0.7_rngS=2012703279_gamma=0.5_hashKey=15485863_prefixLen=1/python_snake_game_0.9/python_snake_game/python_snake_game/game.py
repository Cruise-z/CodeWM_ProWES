"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, including the snake, food,
    and game loop execution.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the game with specified dimensions.
        
        Args:
            width: Width of the game area (default: 20).
            height: Height of the game area (default: 20).
        """
        self._width = width
        self._height = height
        self._snake = Snake()
        self._food = Food(width, height)
        self._game_over = False
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Simple game loop for demonstration purposes
        # In a real implementation, this would include Pygame event handling
        # and rendering logic
        
        # For now, we'll simulate a simple game flow
        # Move snake once
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, self._width, self._height):
            self._game_over = True
            return "Game Over"
        
        # Check if snake ate food
        if Collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
        
        return None
    
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The Snake object.
        """
        return self._snake
    
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The Food object.
        """
        return self._food
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
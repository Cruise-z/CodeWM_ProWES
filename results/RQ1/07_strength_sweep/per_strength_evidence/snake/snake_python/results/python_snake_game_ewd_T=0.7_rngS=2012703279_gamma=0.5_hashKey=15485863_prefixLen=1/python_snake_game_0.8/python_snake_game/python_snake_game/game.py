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
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the main game loop.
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
    
    @property
    def width(self) -> int:
        """
        Get the width of the game area.
        
        Returns:
            Width of the game area.
        """
        return self._width
    
    @property
    def height(self) -> int:
        """
        Get the height of the game area.
        
        Returns:
            Height of the game area.
        """
        return self._height
    
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The snake object.
        """
        return self._snake
    
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The food object.
        """
        return self._food
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # For now, just return None to indicate success
        # In a full implementation, this would contain the game loop
        return None
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food generation when needed.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, 
                                   self._width, self._height):
            self._game_over = True
            return
            
        # Check if snake ate the food
        if Collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Generate new food
            self._food.generate_food()
    
    def change_snake_direction(self, direction: str) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: New direction for the snake ("UP", "DOWN", "LEFT", or "RIGHT").
        """
        self._snake.change_direction(direction)
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
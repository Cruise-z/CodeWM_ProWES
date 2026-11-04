"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15) -> None:
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundary.
        
        Args:
            snake_head: Position of the snake's head.
            
        Returns:
            True if head collides with wall, False otherwise.
        """
        head_x, head_y = snake_head
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check.
            
        Returns:
            True if snake collides with itself, False otherwise.
        """
        return snake.is_colliding_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object.
            food: The food object.
            
        Returns:
            True if snake head collides with food, False otherwise.
        """
        return food.is_eaten(snake.head)
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collisions for the snake.
        
        Args:
            snake: The snake object.
            food: The food object.
            
        Returns:
            True if any collision occurred, False otherwise.
        """
        return (self.check_wall_collision(snake.head) or 
                self.check_self_collision(snake) or 
                self.check_food_collision(snake, food))
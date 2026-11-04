"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid
            grid_height: The height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.get_position()
        food_position = food.get_position()
        
        return snake_head == food_position
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object
            
        Returns:
            True if snake head collides with wall, False otherwise
        """
        head_x, head_y = snake.get_position()
        
        # Check if head position is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_game_over(self, snake: Snake) -> bool:
        """
        Check if the game is over due to any collision.
        
        Args:
            snake: The snake object
            
        Returns:
            True if game is over, False otherwise
        """
        return (self.check_wall_collision(snake) or 
                self.check_self_collision(snake))
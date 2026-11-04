"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-food collision and snake-boundary collision.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
    def check_snake_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        return snake_head == food_position
        
    def check_snake_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if snake head collides with boundary, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width * self._segment_size or
            head_y < 0 or head_y >= self._grid_height * self._segment_size):
            return True
            
        return False
        
    def check_snake_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        return snake.check_collision_with_self()
        
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collision types.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if any collision occurs, False otherwise
        """
        return (self.check_snake_food_collision(snake, food) or
                self.check_snake_boundary_collision(snake) or
                self.check_snake_self_collision(snake))
"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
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
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_collision_with_walls(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The current position of the snake's head
            
        Returns:
            True if the head is outside the grid boundaries, False otherwise
        """
        x, y = head_position
        width, height = self._grid_size
        
        return x < 0 or x >= width or y < 0 or y >= height
    
    def check_collision_with_food(self, head_position: Tuple[int, int], 
                                  food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the head and food occupy the same position, False otherwise
        """
        return head_position == food_position
    
    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake instance to check for self-collision
            
        Returns:
            True if the snake's head collides with any of its segments, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_game_over(self, snake: Snake, food: Food) -> bool:
        """
        Check if the game is over due to any collision condition.
        
        Args:
            snake: The snake instance
            food: The food instance
            
        Returns:
            True if the game should end, False otherwise
        """
        head_position = snake.get_head()
        
        # Check wall collision
        if self.check_collision_with_walls(head_position):
            return True
            
        # Check self collision
        if self.check_collision_with_self(snake):
            return True
            
        return False
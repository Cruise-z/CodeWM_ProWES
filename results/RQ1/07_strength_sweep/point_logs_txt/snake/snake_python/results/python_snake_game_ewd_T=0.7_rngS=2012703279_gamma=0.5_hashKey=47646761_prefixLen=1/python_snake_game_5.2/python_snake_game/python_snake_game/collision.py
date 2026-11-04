"""
Collision detection implementation for the snake game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection for the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the walls of the grid.
        
        Args:
            snake: The snake object to check for collisions.
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            
        Returns:
            True if collision with wall occurred, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head position is outside the grid boundaries
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check for collisions.
            
        Returns:
            True if collision with self occurred, False otherwise.
        """
        # Get the head position
        head = snake.head
        
        # Check if head collides with any other segment
        segments = snake.segments
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip head itself
            
            if segment == head:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check for collisions.
            food: The food object to check for collisions.
            
        Returns:
            True if snake head collides with food, False otherwise.
        """
        return snake.head == food.position
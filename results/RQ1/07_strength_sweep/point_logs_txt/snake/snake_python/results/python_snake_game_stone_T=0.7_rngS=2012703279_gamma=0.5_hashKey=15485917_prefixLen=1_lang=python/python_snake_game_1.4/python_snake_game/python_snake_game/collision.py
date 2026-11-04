"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including snake-wall, snake-self,
    and snake-food collisions.
    """

    @staticmethod
    def check_wall_collision(snake: Snake, grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for wall collision
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            True if the snake has hit a boundary, False otherwise
        """
        head_x, head_y = snake.head
        grid_width, grid_height = grid_size
        
        # Check if snake head is outside the grid boundaries
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for self collision
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Get the snake's head position
        head = snake.head
        
        # Check if head position matches any other segment position
        # Skip the first segment since it's the head itself
        segments = snake.get_segments()
        for i, segment in enumerate(segments):
            if i > 0 and segment == head:
                return True
                
        return False

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check for food collision
            food: The Food instance to check against
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        return snake.head == food.get_position()
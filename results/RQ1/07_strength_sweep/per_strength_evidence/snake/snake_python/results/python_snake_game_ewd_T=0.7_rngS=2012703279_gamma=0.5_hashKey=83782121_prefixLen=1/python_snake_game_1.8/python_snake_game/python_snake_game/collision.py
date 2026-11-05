"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake hitting itself,
    snake hitting food, or snake going out of bounds.
    """
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for self-collision
            
        Returns:
            True if the snake's head has collided with any of its segments,
            False otherwise
        """
        if not snake.segments:
            return False
            
        head = snake.head
        # Check if head position matches any segment position (excluding head itself)
        segments_without_head = snake.segments[1:]
        return head in segments_without_head
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake instance to check for food collision
            food: The Food instance to check against
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_boundary_collision(snake: Snake, grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake has hit the game boundary.
        
        Args:
            snake: The Snake instance to check for boundary collision
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            True if the snake's head is outside the grid boundaries,
            False otherwise
        """
        if not snake.segments:
            return False
            
        head_x, head_y = snake.head
        grid_width, grid_height = grid_size
        
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
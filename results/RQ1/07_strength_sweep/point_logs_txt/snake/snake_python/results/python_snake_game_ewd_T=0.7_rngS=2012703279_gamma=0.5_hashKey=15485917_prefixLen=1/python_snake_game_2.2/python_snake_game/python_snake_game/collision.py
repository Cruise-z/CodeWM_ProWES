"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision_with_food(snake_head: Tuple[int, int], 
                                  food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        return snake_head == food_position
    
    @staticmethod
    def check_collision_with_walls(snake_head: Tuple[int, int], 
                                   screen_width: int, 
                                   screen_height: int, 
                                   cell_size: int = 20) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            cell_size: The size of each grid cell in pixels (default: 20)
            
        Returns:
            True if the snake head collides with any wall, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_collision_with_self(snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_body: List of tuples representing the snake's body segments
            
        Returns:
            True if the snake's head collides with any part of its body,
            False otherwise
        """
        if len(snake_body) < 2:
            return False
            
        head = snake_body[0]
        # Check if head collides with any body segment except the head itself
        for segment in snake_body[1:]:
            if segment == head:
                return True
        return False
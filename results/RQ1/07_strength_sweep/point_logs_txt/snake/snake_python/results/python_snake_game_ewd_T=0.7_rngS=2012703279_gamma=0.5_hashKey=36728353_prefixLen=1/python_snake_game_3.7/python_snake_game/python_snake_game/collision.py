"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Python Snake Game.
    
    This class provides methods to check for collisions between the snake
    and various game elements like food, boundaries, and itself.
    """

    @staticmethod
    def check_snake_boundary_collision(snake_head: Tuple[int, int], 
                                     bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            snake_head: A tuple (x, y) representing the snake's head position
            bounds: A tuple (width, height) representing the game area size
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        head_x, head_y = snake_head
        width, height = bounds
        
        return head_x < 0 or head_x >= width or head_y < 0 or head_y >= height
    
    @staticmethod
    def check_snake_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A list of tuples representing snake segment positions
            
        Returns:
            True if self-collision occurred, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        # Skip the head and check against all other segments
        for segment in snake_segments[1:]:
            if segment == head:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake_head: A tuple (x, y) representing the snake's head position
            food_position: A tuple (x, y) representing the food's position
            
        Returns:
            True if snake head is at the food position, False otherwise
        """
        return snake_head == food_position
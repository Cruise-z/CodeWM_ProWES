"""
Collision detection module for the Snake Game.

This module implements the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

import pygame
from typing import Tuple


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay such as snake-self collisions,
    food consumption, and boundary violations.
    """
    
    @staticmethod
    def check_collision_with_self(snake_head: Tuple[int, int], 
                                  snake_body: list) -> bool:
        """
        Check if the snake's head has collided with any part of its body.
        
        Args:
            snake_head: The current position of the snake's head
            snake_body: List of positions of all snake segments except the head
            
        Returns:
            True if collision detected, False otherwise
        """
        return snake_head in snake_body
    
    @staticmethod
    def check_collision_with_boundary(snake_head: Tuple[int, int], 
                                      grid_width: int, 
                                      grid_height: int, 
                                      segment_size: int) -> bool:
        """
        Check if the snake's head has hit any game boundary.
        
        Args:
            snake_head: The current position of the snake's head
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            segment_size: The width and height of each snake segment
            
        Returns:
            True if collision with boundary detected, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside game boundaries
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return True
            
        return False
    
    @staticmethod
    def check_eating_food(snake_head: Tuple[int, int], 
                         food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has eaten the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food item
            
        Returns:
            True if snake head is at the same position as food, False otherwise
        """
        return snake_head == food_position
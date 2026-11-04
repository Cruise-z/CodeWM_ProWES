"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food consumption, and boundary violations.
    """
    
    @staticmethod
    def check_wall_collision(snake_head: Tuple[int, int], 
                           screen_width: int, 
                           screen_height: int, 
                           segment_size: int) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(snake_segments: list, segment_size: int) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if the snake's head collides with any body segment, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        
        # Check if head position matches any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if segment == head:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position
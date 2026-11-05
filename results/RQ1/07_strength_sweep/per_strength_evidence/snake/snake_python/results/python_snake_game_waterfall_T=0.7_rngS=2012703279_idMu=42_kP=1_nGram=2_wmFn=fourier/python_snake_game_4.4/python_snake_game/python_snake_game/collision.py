"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles all collision-related
logic including snake-food collisions and snake-self collisions.
"""

import pygame
from typing import Tuple


class Collision:
    """
    Handles collision detection for the Snake Game.
    
    This class provides methods to check if the snake has collided with food
    or with itself, which are core game mechanics.
    """
    
    @staticmethod
    def check_food_collision(snake_head: pygame.Rect, food_position: pygame.Rect) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The pygame.Rect representing the snake's head position.
            food_position: The pygame.Rect representing the food's position.
            
        Returns:
            True if the snake head collides with the food, False otherwise.
        """
        return snake_head.colliderect(food_position)
    
    @staticmethod
    def check_self_collision(snake_segments: Tuple[pygame.Rect, ...]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A tuple of pygame.Rect objects representing all snake segments.
            
        Returns:
            True if the snake's head collides with any body segment, False otherwise.
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head.colliderect(segment):
                return True
                
        return False
"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-head with food, snake-head with boundaries,
    and snake-head with its own body.
    """
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_rect: pygame.Rect) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: Tuple (x, y) representing the snake head position
            food_rect: pygame.Rect object representing the food
            
        Returns:
            True if collision occurs, False otherwise
        """
        head_rect = pygame.Rect(snake_head[0], snake_head[1], 20, 20)
        return head_rect.colliderect(food_rect)
    
    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int], 
                               screen_width: int, 
                               screen_height: int) -> bool:
        """
        Check if the snake head collides with the game boundaries.
        
        Args:
            snake_head: Tuple (x, y) representing the snake head position
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            
        Returns:
            True if collision occurs, False otherwise
        """
        x, y = snake_head
        return x < 0 or x >= screen_width or y < 0 or y >= screen_height
    
    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head collides with its own body.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
            
        Returns:
            True if collision occurs, False otherwise
        """
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False
"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check if the snake has collided
    with food or with itself.
    """
    
    @staticmethod
    def check_collision(snake_head: Tuple[int, int], 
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
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
            
        Returns:
            True if self-collision occurs, False otherwise
        """
        # Get the head position
        head = snake_segments[0]
        
        # Check if head collides with any body segment
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False
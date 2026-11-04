"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake and various game elements.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check for collisions between
    the snake's head and food, as well as between the snake's head
    and its own body segments.
    """

    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size

    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        # Create rectangles for collision detection
        snake_rect = pygame.Rect(snake_head[0], snake_head[1], 
                               self.segment_size, self.segment_size)
        food_rect = pygame.Rect(food_position[0], food_position[1], 
                              self.segment_size, self.segment_size)
        
        # Check if rectangles intersect
        return snake_rect.colliderect(food_rect)

    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            snake_segments: A list of (x, y) coordinates of all snake segments
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        # Skip the head when checking for collisions with body
        body_segments = snake_segments[1:]
        
        # Create rectangle for snake head
        head_rect = pygame.Rect(snake_head[0], snake_head[1], 
                              self.segment_size, self.segment_size)
        
        # Check if head collides with any body segment
        for segment in body_segments:
            segment_rect = pygame.Rect(segment[0], segment[1], 
                                     self.segment_size, self.segment_size)
            if head_rect.colliderect(segment_rect):
                return True
                
        return False
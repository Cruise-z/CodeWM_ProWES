"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles checking
for collisions between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-self collisions, food collisions, and boundary collisions.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_positions: list, food_position: Tuple[int, int],
                       boundaries_enabled: bool = True) -> dict:
        """
        Check for various collision scenarios.
        
        Args:
            snake_head: The current position of the snake's head
            snake_positions: List of all snake segment positions
            food_position: The current position of the food
            boundaries_enabled: Whether boundary collision should be checked
            
        Returns:
            Dictionary containing collision status for different scenarios
        """
        collisions = {
            'with_self': False,
            'with_food': False,
            'with_boundary': False
        }
        
        # Check collision with self
        if len(snake_positions) > 1:
            # Check if head position matches any body segment
            for i, segment in enumerate(snake_positions):
                if i == 0:  # Skip head
                    continue
                if segment == snake_head:
                    collisions['with_self'] = True
                    break
        
        # Check collision with food
        if snake_head == food_position:
            collisions['with_food'] = True
        
        # Check collision with boundaries
        if boundaries_enabled:
            head_x, head_y = snake_head
            if (head_x < 0 or head_x >= self.screen_width or
                head_y < 0 or head_y >= self.screen_height):
                collisions['with_boundary'] = True
        
        return collisions
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_positions: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_head: The current position of the snake's head
            snake_positions: List of all snake segment positions
            
        Returns:
            True if collision with self occurs, False otherwise
        """
        # Check if head position matches any body segment
        for i, segment in enumerate(snake_positions):
            if i == 0:  # Skip head
                continue
            if segment == snake_head:
                return True
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if collision with food occurs, False otherwise
        """
        return snake_head == food_position
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with game boundaries.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if collision with boundary occurs, False otherwise
        """
        head_x, head_y = snake_head
        if (head_x < 0 or head_x >= self.screen_width or
            head_y < 0 or head_y >= self.screen_height):
            return True
        return False
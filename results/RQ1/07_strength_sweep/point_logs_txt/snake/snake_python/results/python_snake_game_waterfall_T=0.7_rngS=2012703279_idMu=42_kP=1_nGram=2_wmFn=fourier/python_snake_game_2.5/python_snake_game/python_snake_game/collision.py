"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles checking
for collisions between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, food collection, and boundary violations.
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
                       food_position: Tuple[int, int],
                       snake_positions: List[Tuple[int, int]]) -> dict:
        """
        Check for various collision scenarios.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            snake_positions: List of all snake segment positions
            
        Returns:
            Dictionary containing collision status for different scenarios
        """
        # Check if snake head collides with food
        food_collision = self._check_food_collision(snake_head, food_position)
        
        # Check if snake head collides with itself
        self_collision = self._check_self_collision(snake_head, snake_positions)
        
        # Check if snake head goes out of bounds
        boundary_collision = self._check_boundary_collision(snake_head)
        
        return {
            "food": food_collision,
            "self": self_collision,
            "boundary": boundary_collision
        }
    
    def _check_food_collision(self, snake_head: Tuple[int, int], 
                            food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if collision detected, False otherwise
        """
        return snake_head == food_position
    
    def _check_self_collision(self, snake_head: Tuple[int, int], 
                            snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head has collided with its own body.
        
        Args:
            snake_head: The current position of the snake's head
            snake_positions: List of all snake segment positions
            
        Returns:
            True if collision detected, False otherwise
        """
        # Skip checking against the last segment (tail) as it's about to move
        body_positions = snake_positions[1:]
        return snake_head in body_positions
    
    def _check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has gone out of game boundaries.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if collision detected, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
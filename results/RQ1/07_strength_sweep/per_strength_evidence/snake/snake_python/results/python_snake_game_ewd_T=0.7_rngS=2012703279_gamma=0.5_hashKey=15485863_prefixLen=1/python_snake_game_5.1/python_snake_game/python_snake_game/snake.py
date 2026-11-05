"""
Snake entity module for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a list of body segments and has methods
    for moving, growing, and checking collisions.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.body: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each body segment, with the head moving
        according to the current direction and other segments following
        the previous segment's position.
        """
        # Get the current head position
        head_x, head_y = self.body[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0] * self.segment_size
        new_head_y = head_y + self.direction[1] * self.segment_size
        
        # Insert new head position at the beginning of the body
        self.body.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (unless we're growing)
        # This is handled by the grow method when appropriate
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Get the position of the last segment
        tail_x, tail_y = self.body[-1]
        
        # Add a new segment at the same position as the tail
        # The snake will effectively grow without changing its position
        self.body.append((tail_x, tail_y))
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: New direction as (dx, dy) where dx and dy are -1, 0, or 1
        """
        # Prevent 180-degree turns (can't reverse direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self.body[0]
    
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get positions of all body segments.
        
        Returns:
            A list of (x, y) coordinates for each body segment
        """
        return self.body.copy()
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        head = self.get_head_position()
        # Check if head position matches any body segment position (excluding head)
        return head in self.body[1:]
    
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self.body = [initial_position]
        self.direction = (1, 0)
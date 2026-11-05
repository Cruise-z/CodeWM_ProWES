"""
Snake entity module for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or game boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: str = "RIGHT"
        self.grow_pending: bool = False
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and if growth is pending,
        a new segment is added at the tail. Otherwise, the tail segment is removed.
        """
        # Get current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        if self.direction == "UP":
            new_head = (head_x, head_y - self.segment_size)
        elif self.direction == "DOWN":
            new_head = (head_x, head_y + self.segment_size)
        elif self.direction == "LEFT":
            new_head = (head_x - self.segment_size, head_y)
        elif self.direction == "RIGHT":
            new_head = (head_x + self.segment_size, head_y)
        else:
            # Invalid direction - keep current head position
            new_head = (head_x, head_y)
            
        # Add new head position to beginning of segments list
        self.segments.insert(0, new_head)
        
        # Remove last segment unless we're growing
        if not self.grow_pending:
            self.segments.pop()
        else:
            # Reset grow flag after using it
            self.grow_pending = False
            
    def grow(self) -> None:
        """
        Mark the snake to grow by one segment.
        
        The snake will add a new segment in the next move operation.
        This is typically called when the snake eats food.
        """
        self.grow_pending = True
        
    def change_direction(self, new_direction: str) -> None:
        """
        Change the direction of the snake movement.
        
        Prevents 180-degree turns (e.g., from RIGHT to LEFT).
        
        Args:
            new_direction: The new direction ("UP", "DOWN", "LEFT", or "RIGHT")
        """
        # Prevent 180-degree turns
        if (
            (new_direction == "UP" and self.direction != "DOWN") or
            (new_direction == "DOWN" and self.direction != "UP") or
            (new_direction == "LEFT" and self.direction != "RIGHT") or
            (new_direction == "RIGHT" and self.direction != "LEFT")
        ):
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self.segments[0]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake's segments.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments.copy()
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head has collided with any body segment, False otherwise
        """
        head = self.get_head_position()
        # Check if head position matches any body segment (excluding head itself)
        for segment in self.segments[1:]:
            if segment == head:
                return True
        return False
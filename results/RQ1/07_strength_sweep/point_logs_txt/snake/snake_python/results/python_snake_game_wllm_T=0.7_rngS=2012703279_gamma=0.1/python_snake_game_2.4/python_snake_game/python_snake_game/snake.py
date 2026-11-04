"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with a starting position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: str = "RIGHT"
        self.grow_pending: bool = False
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the snake's segments by removing the tail and adding
        a new head based on the current direction.
        """
        # Get current head position
        head_x, head_y = self.head
        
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
            # Default to right if direction is invalid
            new_head = (head_x + self.segment_size, head_y)
            
        # Add new head at the beginning
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if not self.grow_pending:
            self._segments.pop()
        else:
            # Reset grow flag after growing
            self.grow_pending = False
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method is typically called when the snake eats food.
        """
        # Mark that we want to grow in the next move
        self.grow_pending = True
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Prevent 180-degree turns
        if (new_direction == "UP" and self.direction != "DOWN") or \
           (new_direction == "DOWN" and self.direction != "UP") or \
           (new_direction == "LEFT" and self.direction != "RIGHT") or \
           (new_direction == "RIGHT" and self.direction != "LEFT"):
            self.direction = new_direction
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any of its segments, False otherwise
        """
        # Get head position
        head = self.head
        
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(self._segments):
            if i == 0:  # Skip head
                continue
            if head == segment:
                return True
                
        return False
    
    def get_rect(self, position: Tuple[int, int]) -> pygame.Rect:
        """
        Get a pygame.Rect object representing a segment at the given position.
        
        Args:
            position: The (x, y) position of the segment
            
        Returns:
            A pygame.Rect object representing the segment
        """
        return pygame.Rect(position[0], position[1], self.segment_size, self.segment_size)
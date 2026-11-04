"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing snake segments.
                              Defaults to a horizontal line of 3 segments.
        """
        if initial_position is None:
            # Default initial position: horizontal line at center
            self._segments = [(5, 10), (4, 10), (3, 10)]
        else:
            self._segments = initial_position[:]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment position.
        """
        return self._segments[:]
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._segments[0]
    
    def move(self, direction: Tuple[int, int]) -> None:
        """
        Move the snake in the specified direction.
        
        Args:
            direction: Tuple (dx, dy) indicating movement direction.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail (unless we're growing)
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        """
        # Get the position of the last segment
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)
    
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: Tuple (x, y) to check for collision.
            
        Returns:
            True if collision occurs, False otherwise.
        """
        return position in self._segments
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake collides with itself.
        
        Returns:
            True if self-collision occurs, False otherwise.
        """
        # Check if head collides with any other segment
        head = self.head
        return head in self._segments[1:]
    
    def reset(self) -> None:
        """
        Reset the snake to its initial state.
        """
        # Reset to default initial position
        self._segments = [(5, 10), (4, 10), (3, 10)]
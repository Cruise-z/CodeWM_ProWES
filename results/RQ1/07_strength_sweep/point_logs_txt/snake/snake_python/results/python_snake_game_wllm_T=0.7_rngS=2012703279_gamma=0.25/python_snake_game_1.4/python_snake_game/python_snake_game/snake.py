"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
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
            
        # Direction: (dx, dy) where dx and dy are -1, 0, or 1
        self._direction = (1, 0)  # Start moving right
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing snake segments.
        """
        return self._segments[:]
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the head position of the snake.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._segments[0]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction,
        and the tail follows by removing the last segment.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail (unless we're growing)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows by keeping the tail segment when moving,
        effectively increasing the length.
        """
        if not self._segments:
            return
            
        # Add a new segment at the tail position
        tail = self._segments[-1]
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
                          Must be perpendicular to current direction.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * self._direction[0] == 0 and 
            new_direction[1] * self._direction[1] == 0):
            self._direction = new_direction
            
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: Tuple (x, y) to check for collision.
            
        Returns:
            True if the position collides with the snake, False otherwise.
        """
        return position in self._segments
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake's head collides with any of its body segments.
        
        Returns:
            True if the snake collides with itself, False otherwise.
        """
        head = self.head
        # Check if head position appears elsewhere in segments
        return head in self._segments[1:]
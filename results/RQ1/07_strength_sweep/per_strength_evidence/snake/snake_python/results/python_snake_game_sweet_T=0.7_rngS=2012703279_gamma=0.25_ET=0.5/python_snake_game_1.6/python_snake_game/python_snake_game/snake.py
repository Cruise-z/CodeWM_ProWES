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
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._segments[0]
        
    def move(self) -> str:
        """
        Move the snake one step in its current direction.
        
        Returns:
            str: Status message indicating successful movement.
        """
        if not self._segments:
            return "Cannot move empty snake"
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at the beginning
        self._segments.insert(0, new_head)
        
        return "Snake moved successfully"
        
    def grow(self) -> str:
        """
        Grow the snake by adding a new segment at the tail.
        
        Returns:
            str: Status message indicating successful growth.
        """
        if not self._segments:
            return "Cannot grow empty snake"
            
        # Add a new segment at the tail (last position)
        tail = self._segments[-1]
        self._segments.append(tail)
        
        return "Snake grew successfully"
        
    def change_direction(self, new_direction: Tuple[int, int]) -> str:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
            
        Returns:
            str: Status message indicating direction change result.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            return "Direction changed successfully"
        else:
            return "Invalid direction change (cannot turn 180 degrees)"
            
    def get_direction(self) -> Tuple[int, int]:
        """
        Get the current direction of the snake.
        
        Returns:
            Tuple (dx, dy) representing the current direction.
        """
        return self._direction
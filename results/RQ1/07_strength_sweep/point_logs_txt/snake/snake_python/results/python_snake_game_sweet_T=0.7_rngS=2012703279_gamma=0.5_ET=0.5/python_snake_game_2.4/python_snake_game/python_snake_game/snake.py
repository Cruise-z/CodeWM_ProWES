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
            List of (x, y) coordinates representing each segment.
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
        
    def move(self, direction: Tuple[int, int]) -> str:
        """
        Move the snake in the specified direction.
        
        Args:
            direction: Tuple (dx, dy) indicating movement direction.
            
        Returns:
            str: Movement status message.
        """
        # Update direction
        self._direction = direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at beginning of segments list
        self._segments.insert(0, new_head)
        
        # Return success message
        return "Snake moved successfully"
        
    def grow(self) -> str:
        """
        Grow the snake by adding a new segment at the tail.
        
        Returns:
            str: Growth status message.
        """
        # Keep the tail segment (last element) to maintain snake length
        # This effectively adds a new head without removing the tail
        # In actual implementation, we'd want to keep the tail when not eating food
        # But for simplicity here, we just add a new head and assume tail removal elsewhere
        
        # Actually, let's re-implement this correctly - grow means add a new head
        # without removing the tail, unless we're told to remove the tail
        # The typical behavior is to add a new head and remove the tail when not growing
        # Since this is a "grow" method, we'll assume we don't remove the tail yet
        # This requires knowing whether we ate food, but we're keeping this simple
        
        # For now, we'll just add a new head segment (this is the grow operation)
        # The tail removal would happen in the game loop
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        self._segments.insert(0, new_head)
        
        return "Snake grew successfully"
        
    def get_direction(self) -> Tuple[int, int]:
        """
        Get the current movement direction of the snake.
        
        Returns:
            Tuple (dx, dy) representing the current direction.
        """
        return self._direction
        
    def set_direction(self, direction: Tuple[int, int]) -> str:
        """
        Set the movement direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) indicating desired movement direction.
            
        Returns:
            str: Direction change status message.
        """
        # Prevent 180-degree turns (can't reverse direction)
        if (direction[0] * -1, direction[1] * -1) != self._direction:
            self._direction = direction
            return "Direction changed successfully"
        else:
            return "Cannot turn 180 degrees"
            
    def reset(self, initial_position: List[Tuple[int, int]] = None) -> str:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: New initial position for the snake.
                              If None, uses default starting position.
                              
        Returns:
            str: Reset status message.
        """
        if initial_position is None:
            # Reset to default position
            self._segments = [(5, 10), (4, 10), (3, 10)]
        else:
            self._segments = initial_position[:]
            
        self._direction = (1, 0)  # Reset direction to right
        
        return "Snake reset successfully"
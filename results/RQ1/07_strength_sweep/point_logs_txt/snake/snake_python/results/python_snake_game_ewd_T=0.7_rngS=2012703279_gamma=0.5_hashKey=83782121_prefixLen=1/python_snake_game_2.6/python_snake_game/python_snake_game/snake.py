"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position management within the game.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to player input.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting coordinates of the snake's head
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x,y coordinates of the snake's head
        """
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self._segments.copy()
        
    def change_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            direction: A tuple (dx, dy) indicating the new direction
        """
        # Prevent 180-degree turns
        if (direction[0] * -1, direction[1] * -1) != self._direction:
            self._direction = direction
            
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        if not self._segments:
            return
            
        # Add a new segment at the tail position (last segment)
        tail = self._segments[-1]
        self._segments.append(tail)
        
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting coordinates of the snake's head
        """
        self._segments = [initial_position]
        self._direction = (1, 0)
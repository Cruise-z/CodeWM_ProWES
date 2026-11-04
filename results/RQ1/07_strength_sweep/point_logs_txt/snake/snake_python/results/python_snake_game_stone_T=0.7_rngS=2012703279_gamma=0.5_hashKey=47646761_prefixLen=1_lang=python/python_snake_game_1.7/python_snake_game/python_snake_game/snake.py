"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: str = "RIGHT"):
        """
        Initialize the snake with an initial position and direction.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            initial_direction: The initial direction of movement ("UP", "DOWN", "LEFT", "RIGHT")
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: str = initial_direction
        self._growth_pending: int = 0
        
        # Define movement deltas for each direction
        self._movement_deltas = {
            "UP": (0, -10),
            "DOWN": (0, 10),
            "LEFT": (-10, 0),
            "RIGHT": (10, 0)
        }
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            Tuple representing the x, y coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of tuples representing the positions of all snake segments
        """
        return self._segments.copy()
    
    @property
    def direction(self) -> str:
        """
        Get the current direction of the snake.
        
        Returns:
            String representing the current direction ("UP", "DOWN", "LEFT", "RIGHT")
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's position by adding a new head segment and removing the tail
        unless growth is pending.
        """
        # Get the current head position
        current_head = self.head
        
        # Calculate new head position based on direction
        delta_x, delta_y = self._movement_deltas[self._direction]
        new_head = (current_head[0] + delta_x, current_head[1] + delta_y)
        
        # Add new head segment
        self._segments.insert(0, new_head)
        
        # Remove tail segment if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will not actually add a segment until the next move.
        This allows for proper game mechanics where growth happens after eating food.
        """
        self._growth_pending += 1
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the direction of the snake.
        
        Prevents 180-degree turns (e.g., from UP to DOWN).
        
        Args:
            new_direction: The new direction to set ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Prevent 180-degree turns
        if (new_direction == "UP" and self._direction != "DOWN") or \
           (new_direction == "DOWN" and self._direction != "UP") or \
           (new_direction == "LEFT" and self._direction != "RIGHT") or \
           (new_direction == "RIGHT" and self._direction != "LEFT"):
            self._direction = new_direction
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments, False otherwise
        """
        head = self.head
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(self._segments):
            if i == 0:  # Skip head segment
                continue
            if segment == head:
                return True
        return False
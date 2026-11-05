"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """Represents the snake entity in the game."""
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None):
        """
        Initialize the snake with an optional initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's body segments.
                              Defaults to a horizontal snake at the center of the screen.
        """
        if initial_position is None:
            # Default position: 3 segments horizontally in the center
            self.body = [(10, 10), (9, 10), (8, 10)]
        else:
            self.body = initial_position
            
        # Direction of movement: (dx, dy) where dx and dy are -1, 0, or 1
        self.direction = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body by removing the tail and adding a new head
        at the position determined by the current direction.
        """
        # Get the current head position
        head_x, head_y = self.body[0]
        
        # Calculate new head position based on direction
        new_head = (head_x + self.direction[0], head_y + self.direction[1])
        
        # Add new head to the beginning of the body
        self.body.insert(0, new_head)
        
        # Remove the tail (last element) to maintain length
        self.body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. The new segment is added at the 
        position of the current tail.
        """
        # Get the current tail position
        tail_x, tail_y = self.body[-1]
        
        # Add new tail segment (same as current tail)
        self.body.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction of movement.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction.
                          Must be orthogonal to the current direction to prevent
                          180-degree turns.
        """
        # Prevent 180-degree turns (can't move opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            A tuple (x, y) representing the head position.
        """
        return self.body[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake's body segments.
        
        Returns:
            A list of tuples [(x1, y1), (x2, y2), ...] representing all body positions.
        """
        return self.body.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        head = self.get_head_position()
        # Check if head position matches any body segment (excluding head itself)
        for segment in self.body[1:]:
            if segment == head:
                return True
        return False
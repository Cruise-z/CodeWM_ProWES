"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game mechanics.
    
    This class manages the game state, including snake movement, food generation,
    collision detection, and game progression.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the result of the game execution.
        """
        # Game loop
        while not self._game_over:
            # Process input (in a real implementation, this would handle user input)
            # For now, we'll simulate a simple movement
            
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            collision_result = self._collision.check_collision(self._snake, self._food)
            
            # Handle collision results
            if collision_result == "self" or collision_result == "boundary":
                self._game_over = True
                return "Game over! Snake collided with itself or boundary."
            elif collision_result == "food":
                # Snake ate food
                self._snake.grow()
                self._score += 1
                self._food.generate_food()
            
            # In a real game, we would render here and handle input
            
        return "Game completed successfully"
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score of the game.
        """
        return self._score
    
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The snake object.
        """
        return self._snake
    
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The food object.
        """
        return self._food
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
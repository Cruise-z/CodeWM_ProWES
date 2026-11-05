"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Optional[list] = None):
        """
        Initialize the game with optional grid size and snake position.
        
        Args:
            grid_size: A tuple (width, height) representing the game grid dimensions.
                       Defaults to a 20x20 grid.
            initial_snake_position: List of (x, y) tuples representing the snake's 
                                    initial body segments. Defaults to a horizontal line.
        """
        self._grid_width, self._grid_height = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((600, 600))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._score
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop until game over.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move the snake
            self._snake.move(self._snake._direction)
            
            # Check for collisions
            if (self._collision.check_wall_collision(self._snake) or 
                self._collision.check_self_collision(self._snake)):
                self._game_over = True
                
            # Check if snake ate food
            if self._collision.check_collision(self._snake, self._food):
                # Grow the snake and generate new food
                self._snake.grow()
                self._food.generate_food()
                self._score += 1
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # Adjust this value to control game speed
        
        # Clean up pygame
        pygame.quit()
        
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        return None
        
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0), 
                (segment[0] * 30, segment[1] * 30, 30, 30)
            )
        
        # Draw the food
        pygame.draw.rect(
            self._screen, 
            (255, 0, 0), 
            (self._food.position[0] * 30, self._food.position[1] * 30, 30, 30)
        )
        
        # Update the display
        pygame.display.flip()
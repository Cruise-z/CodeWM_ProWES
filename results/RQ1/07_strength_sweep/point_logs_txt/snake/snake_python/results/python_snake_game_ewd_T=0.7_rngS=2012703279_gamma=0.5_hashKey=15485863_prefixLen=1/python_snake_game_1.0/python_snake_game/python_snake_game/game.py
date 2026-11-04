"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
import pygame

from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, including the snake, food,
    and collision detection, and controls the game loop.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the game with specified dimensions.
        
        Args:
            width: Width of the game area.
            height: Height of the game area.
        """
        self._width = width
        self._height = height
        self._snake = Snake()
        self._food = Food((width, height))
        self._collision = Collision()
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score of the game.
        """
        return self._score
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen = pygame.display.set_mode((self._width * cell_size, self._height * cell_size))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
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
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Move the snake
            if not self._snake.move((self._width, self._height)):
                self._game_over = True
                break
                
            # Check if food is eaten
            if self._food.is_eaten(self._snake.body):
                self._snake.grow()
                self._score += 10
                self._food.generate_food()
                
                # Ensure food doesn't appear on snake
                while self._food.position in self._snake.body:
                    self._food.generate_food()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.body:
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    (segment[0] * cell_size, segment[1] * cell_size, cell_size, cell_size)
                )
            
            # Draw food
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                (self._food.position[0] * cell_size, self._food.position[1] * cell_size, cell_size, cell_size)
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up pygame
        pygame.quit()
        
        # Return appropriate result
        if self._game_over:
            return "Game Over"
        return None
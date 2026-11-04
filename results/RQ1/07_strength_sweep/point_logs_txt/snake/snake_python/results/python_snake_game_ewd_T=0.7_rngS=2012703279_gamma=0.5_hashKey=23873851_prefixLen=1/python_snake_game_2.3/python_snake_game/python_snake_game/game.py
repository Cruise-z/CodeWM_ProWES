"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, handles user input, updates
    the game objects, and determines game outcomes.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15) -> None:
        """
        Initialize the Game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._running = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score of the game.
        """
        return self._score
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes the game window, handles events, updates game state,
        and manages the game lifecycle.
        
        Returns:
            String indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Initialize game state
        self._running = True
        self._score = 0
        
        # Main game loop
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 frames per second
            
        # Clean up pygame resources
        pygame.quit()
        return "success"
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, self._grid_width, self._grid_height):
            # Check if snake ate food
            if Collision.check_food_collision(self._snake, self._food):
                # Grow snake and increase score
                self._snake.grow()
                self._score += 10
                
                # Generate new food
                self._food.generate_food()
                
                # Ensure new food doesn't appear on snake
                while self._food.position in self._snake.body:
                    self._food.generate_food()
            else:
                # Collision with boundary or self - end game
                self._running = False
    
    def _render(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (
                    segment[0] * cell_size,
                    segment[1] * cell_size,
                    cell_size,
                    cell_size
                )
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (
                self._food.position[0] * cell_size,
                self._food.position[1] * cell_size,
                cell_size,
                cell_size
            )
        )
        
        # Update display
        pygame.display.flip()
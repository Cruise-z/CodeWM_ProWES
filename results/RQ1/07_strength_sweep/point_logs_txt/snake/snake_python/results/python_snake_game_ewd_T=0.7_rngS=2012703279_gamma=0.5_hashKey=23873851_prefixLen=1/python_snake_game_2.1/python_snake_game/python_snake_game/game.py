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
    Main game class that manages the game state and orchestration.
    
    This class handles the game loop, user input, updates the game state,
    and determines when the game ends.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15) -> None:
        """
        Initialize the Game with specified grid dimensions.
        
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
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes Pygame, handles events, updates game state,
        and renders the game screen.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Initialize game state
        self._running = True
        self._score = 0
        self._game_over = False
        
        # Generate initial food
        self._food.generate_food()
        
        # Main game loop
        while self._running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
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
            
            # Control frame rate
            clock.tick(10)  # 10 frames per second
            
        # Clean up Pygame
        pygame.quit()
        
        return "success" if not self._game_over else "game_over"
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_self_collision(self._snake) or
            Collision.check_boundary_collision(self._snake, self._grid_width, self._grid_height)):
            self._game_over = True
            return
        
        # Check for food collision
        if Collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
    
    def _render(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render to.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            x, y = segment
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (x * cell_size, y * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_x, food_y = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_x * cell_size, food_y * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()
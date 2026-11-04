"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game outcomes.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 initial_snake_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the Game with specified parameters.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            initial_snake_position: Initial position of the snake's head.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._running = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score.
        """
        return self._score
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Initialize game state
        self._running = True
        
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
            
            # Control frame rate
            clock.tick(10)  # 10 FPS
        
        # Clean up pygame resources
        pygame.quit()
        
        return "success"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food regeneration.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_boundary_collision(self._snake) or 
            self._collision.check_self_collision(self._snake)):
            self._running = False
            return
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and increase score
            self._snake.grow()
            self._score += 1
            
            # Regenerate food at new position
            self._food.regenerate_food(self._snake.segments)
    
    def _render(self, screen, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self._snake.segments:
            rect = pygame.Rect(segment[0] * cell_size, segment[1] * cell_size, 
                              cell_size, cell_size)
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(self._food.position[0] * cell_size, 
                               self._food.position[1] * cell_size, 
                               cell_size, cell_size)
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()
"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the snake game logic."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15) -> None:
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the pygame window, handles events,
        updates game state, and renders the display.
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
            
            # Update game state
            self._update_state()
            
            # Render everything
            self._render(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_results = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle game over conditions
        if collision_results["head_hit_wall"] or collision_results["head_hit_self"]:
            self._game_over = True
            
        # Handle food eating
        if collision_results["head_eats_food"]:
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
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * cell_size, 
                segment[1] * cell_size, 
                cell_size, 
                cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake
            
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * cell_size,
            self._food.position[1] * cell_size,
            cell_size,
            cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Update display
        pygame.display.flip()
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current game score.
        """
        return self._score
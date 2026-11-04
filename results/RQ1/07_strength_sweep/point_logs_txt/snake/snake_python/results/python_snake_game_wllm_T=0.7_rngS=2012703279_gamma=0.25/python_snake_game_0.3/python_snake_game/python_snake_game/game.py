"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Dict, Any
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class manages the game state, updates the game elements,
    and handles the main game loop.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the game with specified grid size and snake start position.
        
        Args:
            grid_size: Dimensions of the game grid (width, height)
            initial_snake_position: Starting position of the snake's head (x, y)
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes Pygame, sets up the game window,
        and runs the main game loop until the game ends.
        
        Returns:
            String indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        width = self._grid_size[0] * cell_size
        height = self._grid_size[1] * cell_size
        screen = pygame.display.set_mode((width, height))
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
                    # Handle arrow key presses for direction changes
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
            
            # Draw everything
            self._draw(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if not running:
            return "quit"
        else:
            return "game_over"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions,
        and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Get current game state
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        food_position = self._food.position
        
        # Check for collisions
        collisions = self._collision.check_collision(
            snake_head, snake_segments, food_position
        )
        
        # Handle collisions
        if collisions["self_collision"] or collisions["boundary_collision"]:
            self._game_over = True
        elif collisions["food_collision"]:
            # Snake ate food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(snake_segments)
    
    def _draw(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
            cell_size: Size of each grid cell in pixels
        """
        # Fill background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                pygame.Rect(
                    segment[0] * cell_size,
                    segment[1] * cell_size,
                    cell_size,
                    cell_size
                )
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),
            pygame.Rect(
                self._food.position[0] * cell_size,
                self._food.position[1] * cell_size,
                cell_size,
                cell_size
            )
        )
        
        # Update display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
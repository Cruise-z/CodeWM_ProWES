"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake, Direction
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class manages the game state, updates the game elements,
    and handles the game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, cell_size: int = 30):
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game objects
        initial_snake_position = [(grid_width // 2, grid_height // 2)]
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value.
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
        
        # Set up the display
        screen_width = self._grid_width * self._cell_size
        screen_height = self._grid_height * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock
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
                        self._snake.change_direction(Direction.UP)
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction(Direction.DOWN)
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction(Direction.LEFT)
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction(Direction.RIGHT)
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return "Game Over"
        return None
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food collection,
        collision detection, and score updates.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            self._game_over = True
    
    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw the food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()